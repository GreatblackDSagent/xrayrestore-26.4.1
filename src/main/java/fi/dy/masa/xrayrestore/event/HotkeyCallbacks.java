package fi.dy.masa.xrayrestore.event;

import fi.dy.masa.malilib.config.options.ConfigHotkey;
import fi.dy.masa.malilib.gui.GuiBase;
import fi.dy.masa.malilib.hotkeys.KeyCallbackToggleBooleanConfigWithMessage;
import fi.dy.masa.xrayrestore.config.Configs;
import fi.dy.masa.xrayrestore.config.Hotkeys;
import fi.dy.masa.xrayrestore.gui.GuiConfigs;

public class HotkeyCallbacks {
    public static void registerCallbacks() {
        Hotkeys.OPEN_CONFIG_GUI.getKeybind().setCallback((action, key) -> {
            GuiBase.openGui(new GuiConfigs());
            return true;
        });
        registerToggle(Hotkeys.TOGGLE_XRAY_RESTORE, Configs.Generic.XRAY_RESTORE_ENABLED);
        registerToggle(Hotkeys.TOGGLE_AUTO_RECONNECT, Configs.Generic.AUTO_RECONNECT_ENABLED);
        registerToggle(Hotkeys.TOGGLE_CONTAINER_INTERACTION, Configs.Generic.CONTAINER_INTERACTION_ENABLED);
        registerToggle(Hotkeys.TOGGLE_CONTAINER_HIGHLIGHT, Configs.Generic.CONTAINER_HIGHLIGHT_ENABLED);
    }

    private static void registerToggle(ConfigHotkey hotkey, fi.dy.masa.malilib.config.IConfigBoolean config) {
        hotkey.getKeybind().setCallback(new KeyCallbackToggleBooleanConfigWithMessage(config));
    }
}
