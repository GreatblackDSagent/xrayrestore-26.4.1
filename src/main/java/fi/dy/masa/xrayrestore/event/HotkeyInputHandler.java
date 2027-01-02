package fi.dy.masa.xrayrestore.event;

import fi.dy.masa.malilib.hotkeys.IHotkey;
import fi.dy.masa.malilib.hotkeys.IKeybindManager;
import fi.dy.masa.malilib.hotkeys.IKeybindProvider;
import fi.dy.masa.xrayrestore.Reference;
import fi.dy.masa.xrayrestore.config.Hotkeys;

public class HotkeyInputHandler implements IKeybindProvider {
    @Override
    public void addKeysToMap(IKeybindManager manager) {
        for (IHotkey hotkey : Hotkeys.HOTKEY_LIST) {
            manager.addKeybindToMap(hotkey.getKeybind());
        }
    }

    @Override
    public void addHotkeys(IKeybindManager manager) {
        manager.addHotkeysForCategory(Reference.MOD_NAME, "xrayrestore.hotkeys.category.hotkeys", Hotkeys.HOTKEY_LIST);
    }
}
