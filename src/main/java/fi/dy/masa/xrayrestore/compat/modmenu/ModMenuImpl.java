package fi.dy.masa.xrayrestore.compat.modmenu;

import fi.dy.masa.xrayrestore.gui.GuiConfigs;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

public class ModMenuImpl {
    public IConfigScreenFactory getModConfigScreenFactory() {
        return (modContainer, screen) -> {
            GuiConfigs gui = new GuiConfigs();
            gui.setParent(screen);
            return gui;
        };
    }
}
