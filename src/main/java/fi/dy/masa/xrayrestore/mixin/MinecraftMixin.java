package fi.dy.masa.xrayrestore.mixin;

import fi.dy.masa.xrayrestore.container.ContainerInteractionManager;
import fi.dy.masa.xrayrestore.event.AutoReconnectManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "setScreenAndShow", at = @At("HEAD"))
    private void xrayrestore$onScreenChanged(Screen screen, CallbackInfo ci) {
        AutoReconnectManager.getInstance().onScreenChanged((Minecraft)(Object)this, screen);
    }

    @Inject(method = "pick", at = @At("RETURN"))
    private void xrayrestore$pickContainerThroughBlocks(float partialTicks, CallbackInfo ci) {
        ContainerInteractionManager.pickContainer((Minecraft)(Object)this, partialTicks);
    }
}
