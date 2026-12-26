package dev.greatblack.xrayrestore.mixin;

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

/** 26.4.1 uses this helper to fill the local player render state with the block that blocks the view.
 *  Returning null at HEAD restores the old camera-inside-block see-through behaviour. */
@Mixin(LevelExtractor.class)
public abstract class LevelExtractorMixin {
    @Inject(method = "getViewBlockingStateAndPos", at = @At("HEAD"), cancellable = true)
    private static void xrayrestore$disableViewBlocking(LocalPlayer player, Frustum frustum, CallbackInfoReturnable<Pair<BlockState, BlockPos>> cir) {
        cir.setReturnValue(null);
    }
}
