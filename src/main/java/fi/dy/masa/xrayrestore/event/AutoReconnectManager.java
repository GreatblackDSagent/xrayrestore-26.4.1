package fi.dy.masa.xrayrestore.event;

import fi.dy.masa.malilib.interfaces.IClientTickHandler;
import fi.dy.masa.xrayrestore.config.Configs;
import fi.dy.masa.xrayrestore.mixin.DisconnectedScreenAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

/** Schedules a reconnect after the vanilla DisconnectedScreen appears. */
public class AutoReconnectManager implements IClientTickHandler {
    private static final AutoReconnectManager INSTANCE = new AutoReconnectManager();

    private ServerData lastServer;
    private Screen reconnectParent;
    private long reconnectAtMs;
    private boolean pending;

    public static AutoReconnectManager getInstance() {
        return INSTANCE;
    }

    public void onConnected(ServerData server) {
        if (server != null) {
            this.lastServer = server;
        }
    }

    /** Called before a connection attempt, so a failed attempt still retries the server that was just chosen. */
    public void onConnectAttempt(ServerData server) {
        if (server != null) {
            this.lastServer = server;
        }
    }

    public void onScreenChanged(Minecraft mc, Screen screen) {
        if (screen instanceof DisconnectedScreen) {
            if (!Configs.Generic.AUTO_RECONNECT_ENABLED.getBooleanValue()) {
                this.cancel();
                return;
            }
            ServerData data = this.lastServer != null ? this.lastServer : mc.getCurrentServer();
            if (data == null) {
                this.cancel();
                return;
            }
            this.lastServer = data;
            // Keep the screen that was underneath the DisconnectedScreen (server list / title screen),
            // not the DisconnectedScreen itself. Passing the latter as the ConnectScreen parent caused
            // failed reconnect attempts to stack DisconnectedScreen -> DisconnectedScreen -> ...
            Screen parent = ((DisconnectedScreenAccessor) screen).xrayrestore$getParent();
            this.reconnectParent = parent != null ? parent : screen;
            long delaySec = Math.max(1, Configs.Generic.AUTO_RECONNECT_INTERVAL_SECONDS.getIntegerValue());
            this.reconnectAtMs = System.currentTimeMillis() + delaySec * 1000L;
            this.pending = true;
        } else if (this.pending) {
            // The user clicked back to the title/server list, or another screen replaced the disconnect screen.
            this.cancel();
        }
    }

    private void cancel() {
        this.pending = false;
        this.reconnectParent = null;
    }

    @Override
    public void onClientTick(Minecraft mc) {
        if (!this.pending) {
            return;
        }
        if (!Configs.Generic.AUTO_RECONNECT_ENABLED.getBooleanValue()) {
            this.cancel();
            return;
        }
        if (System.currentTimeMillis() < this.reconnectAtMs) {
            return;
        }
        ServerData data = this.lastServer;
        Screen parent = this.reconnectParent;
        this.pending = false;
        this.reconnectParent = null;
        if (data == null || parent == null) {
            return;
        }
        ServerAddress address = ServerAddress.parseString(data.ip);
        ConnectScreen.startConnecting(parent, mc, address, data, false, null);
    }
}
