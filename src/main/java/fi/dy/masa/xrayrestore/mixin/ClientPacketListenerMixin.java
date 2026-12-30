package fi.dy.masa.xrayrestore.mixin;

import fi.dy.masa.xrayrestore.event.AutoReconnectManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.CommonListenerCookie;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void xrayrestore$rememberServer(Minecraft minecraft, Connection connection, CommonListenerCookie cookie, CallbackInfo ci) {
        ServerData data = ((ClientPacketListener)(Object)this).getServerData();
        if (data != null) {
            AutoReconnectManager.getInstance().onConnected(data);
        }
    }
}
