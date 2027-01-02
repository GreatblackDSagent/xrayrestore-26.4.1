package fi.dy.masa.xrayrestore.container;

import java.util.List;
import java.util.Locale;

import fi.dy.masa.malilib.interfaces.IClientTickHandler;
import fi.dy.masa.xrayrestore.config.Configs;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gizmos.GizmoStyle;
import net.minecraft.gizmos.Gizmos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Picks containers within the player's block reach even when hidden behind other blocks, and highlights them. */
public class ContainerInteractionManager implements IClientTickHandler {
    private static final ContainerInteractionManager INSTANCE = new ContainerInteractionManager();

    public static ContainerInteractionManager getInstance() {
        return INSTANCE;
    }

    private static String normalize(String id) {
        String s = id.trim().toLowerCase(Locale.ROOT);
        if (s.isEmpty() || s.indexOf(':') >= 0) {
            return s;
        }
        return "minecraft:" + s;
    }

    private static boolean isListed(List<String> list, String id) {
        for (String entry : list) {
            if (normalize(entry).equals(id)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isOperableContainer(Minecraft mc, BlockPos pos, BlockState state) {
        boolean container = state.getBlock() instanceof EnderChestBlock;
        if (!container) {
            BlockEntity be = mc.level.getBlockEntity(pos);
            container = be instanceof Container;
        }
        if (!container) {
            return false;
        }
        Identifier id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        String key = id.toString();
        List<String> whitelist = Configs.Generic.CONTAINER_WHITELIST.getStrings();
        List<String> blacklist = Configs.Generic.CONTAINER_BLACKLIST.getStrings();
        if (!whitelist.isEmpty() && !isListed(whitelist, key)) {
            return false;
        }
        return !isListed(blacklist, key);
    }

    private static boolean withinReach(Vec3 eye, BlockPos pos, double reach) {
        AABB box = new AABB(pos);
        double dx = Math.max(Math.max(box.minX - eye.x, 0.0), eye.x - box.maxX);
        double dy = Math.max(Math.max(box.minY - eye.y, 0.0), eye.y - box.maxY);
        double dz = Math.max(Math.max(box.minZ - eye.z, 0.0), eye.z - box.maxZ);
        return dx * dx + dy * dy + dz * dz <= reach * reach;
    }

    /** Called at the end of Minecraft.pick(float); replaces the vanilla hit with the nearest hidden container hit. */
    public static void pickContainer(Minecraft mc, float partialTicks) {
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null || player.isSpectator()) {
            return;
        }
        if (!Configs.Generic.CONTAINER_INTERACTION_ENABLED.getBooleanValue()) {
            return;
        }
        Vec3 eye = player.getEyePosition(partialTicks);
        Vec3 look = player.getViewVector(partialTicks);
        double reach = player.blockInteractionRange();
        Vec3 end = eye.add(look.scale(reach));
        double reachSq = reach * reach;
        BlockPos center = player.blockPosition();
        int r = (int) Math.ceil(reach);
        BlockHitResult best = null;
        double bestDistSq = Double.MAX_VALUE;
        for (BlockPos pos : BlockPos.betweenClosed(center.getX() - r, center.getY() - r, center.getZ() - r, center.getX() + r, center.getY() + r, center.getZ() + r)) {
            BlockState state = mc.level.getBlockState(pos);
            if (!isOperableContainer(mc, pos, state)) {
                continue;
            }
            VoxelShape shape = state.getShape(mc.level, pos);
            if (shape.isEmpty()) {
                continue;
            }
            BlockHitResult hit = shape.clip(eye, end, pos.immutable());
            if (hit == null) {
                continue;
            }
            double d = hit.getLocation().distanceToSqr(eye);
            if (d <= reachSq && d < bestDistSq) {
                bestDistSq = d;
                best = hit;
            }
        }
        if (best != null) {
            mc.hitResult = best;
        }
    }

    @Override
    public void onClientTick(Minecraft mc) {
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null || player.isSpectator()) {
            return;
        }
        if (!Configs.Generic.CONTAINER_INTERACTION_ENABLED.getBooleanValue() || !Configs.Generic.CONTAINER_HIGHLIGHT_ENABLED.getBooleanValue()) {
            return;
        }
        double reach = player.blockInteractionRange();
        Vec3 eye = player.getEyePosition();
        BlockPos center = player.blockPosition();
        int r = (int) Math.ceil(reach);
        GizmoStyle style = GizmoStyle.stroke(Configs.Generic.CONTAINER_HIGHLIGHT_COLOR.getIntegerValue());
        try (Gizmos.TemporaryCollection ignored = mc.collectPerTickGizmos()) {
            for (BlockPos pos : BlockPos.betweenClosed(center.getX() - r, center.getY() - r, center.getZ() - r, center.getX() + r, center.getY() + r, center.getZ() + r)) {
                if (!withinReach(eye, pos, reach)) {
                    continue;
                }
                BlockState state = mc.level.getBlockState(pos);
                if (!isOperableContainer(mc, pos, state)) {
                    continue;
                }
                Gizmos.cuboid(pos.immutable(), style).setAlwaysOnTop();
            }
        }
    }
}
