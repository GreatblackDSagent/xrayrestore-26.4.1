package fi.dy.masa.xrayrestore.mixin;

import fi.dy.masa.xrayrestore.config.Configs;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Minecraft 26.4.1 uses this helper to fill the local player render state with the block blocking the view.
 *  Returning null at HEAD restores camera-inside-block see-through (e.g. Tweakeroo Free Camera). */
@Mixin(LevelExtractor.class)
public abstract class LevelExtractorMixin {
    @Inject(method = "getViewBlockingStateAndPos", at = @At("HEAD"), cancellable = true)
    private static void xrayrestore$disableViewBlocking(LocalPlayer player, Frustum frustum, CallbackInfoReturnable<Pair<BlockState, BlockPos>> cir) {
        if (Configs.Generic.XRAY_RESTORE_ENABLED.getBooleanValue()) {
            cir.setReturnValue(null);
        }
    }
}
