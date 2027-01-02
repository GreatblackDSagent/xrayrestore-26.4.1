package fi.dy.masa.xrayrestore.config;

import java.util.List;

import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.xrayrestore.Reference;

public class Hotkeys {
    private static final String HOTKEYS_KEY = Reference.MOD_ID + ".config.hotkeys";

    public static final ConfigHotkey OPEN_CONFIG_GUI = new ConfigHotkey("openConfigGui", "").apply(HOTKEYS_KEY);
    public static final ConfigHotkey TOGGLE_XRAY_RESTORE = new ConfigHotkey("toggleXrayRestore", "").apply(HOTKEYS_KEY);
    public static final ConfigHotkey TOGGLE_AUTO_RECONNECT = new ConfigHotkey("toggleAutoReconnect", "").apply(HOTKEYS_KEY);
    public static final ConfigHotkey TOGGLE_CONTAINER_INTERACTION = new ConfigHotkey("toggleContainerInteraction", "").apply(HOTKEYS_KEY);
    public static final ConfigHotkey TOGGLE_CONTAINER_HIGHLIGHT = new ConfigHotkey("toggleContainerHighlight", "").apply(HOTKEYS_KEY);

    public static final List<ConfigHotkey> HOTKEY_LIST = List.of(
            OPEN_CONFIG_GUI,
            TOGGLE_XRAY_RESTORE,
            TOGGLE_AUTO_RECONNECT,
            TOGGLE_CONTAINER_INTERACTION,
            TOGGLE_CONTAINER_HIGHLIGHT
    );
}
