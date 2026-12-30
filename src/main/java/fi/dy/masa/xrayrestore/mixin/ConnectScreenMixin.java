package fi.dy.masa.xrayrestore.mixin;

import fi.dy.masa.xrayrestore.event.AutoReconnectManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ConnectScreen.class)
public abstract class ConnectScreenMixin {
    @Inject(method = "startConnecting", at = @At("HEAD"))
    private static void xrayrestore$rememberConnectAttempt(Screen parent, Minecraft mc, ServerAddress address, ServerData serverData, boolean quickPlay, TransferState transferState, CallbackInfo ci) {
        AutoReconnectManager.getInstance().onConnectAttempt(serverData);
    }
}
