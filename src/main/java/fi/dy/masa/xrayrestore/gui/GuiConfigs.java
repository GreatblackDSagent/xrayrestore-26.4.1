package fi.dy.masa.xrayrestore.gui;

import java.util.List;

import fi.dy.masa.malilib.gui.GuiConfigsBase;
import fi.dy.masa.xrayrestore.Reference;
import fi.dy.masa.xrayrestore.config.Configs;

public class GuiConfigs extends GuiConfigsBase {
    public GuiConfigs() {
        super(10, 50, Reference.MOD_ID, null, "xrayrestore.gui.title.configs", Reference.MOD_VERSION);
    }

    @Override
    public List<ConfigOptionWrapper> getConfigs() {
        return ConfigOptionWrapper.createFor(Configs.OPTIONS);
    }
}
