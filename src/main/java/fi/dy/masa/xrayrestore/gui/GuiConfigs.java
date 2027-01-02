package fi.dy.masa.xrayrestore.gui;

import java.util.ArrayList;
import java.util.List;

import fi.dy.masa.malilib.gui.GuiConfigsBase;
import fi.dy.masa.xrayrestore.Reference;
import fi.dy.masa.xrayrestore.config.Configs;
import fi.dy.masa.xrayrestore.config.Hotkeys;

public class GuiConfigs extends GuiConfigsBase {
    public GuiConfigs() {
        super(10, 50, Reference.MOD_ID, null, "xrayrestore.gui.title.configs", Reference.MOD_VERSION);
    }

    @Override
    public List<ConfigOptionWrapper> getConfigs() {
        List<ConfigOptionWrapper> configs = new ArrayList<>();
        configs.addAll(ConfigOptionWrapper.createFor(Configs.OPTIONS));
        configs.addAll(ConfigOptionWrapper.createFor(Hotkeys.HOTKEY_LIST));
        return configs;
    }
}
