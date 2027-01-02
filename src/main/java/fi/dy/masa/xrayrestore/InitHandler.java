package fi.dy.masa.xrayrestore;

import fi.dy.masa.malilib.config.ConfigManager;
import fi.dy.masa.malilib.event.InputEventHandler;
import fi.dy.masa.malilib.event.TickHandler;
import fi.dy.masa.malilib.interfaces.IInitializationHandler;
import fi.dy.masa.malilib.registry.Registry;
import fi.dy.masa.malilib.util.data.ModInfo;
import fi.dy.masa.xrayrestore.config.Configs;
import fi.dy.masa.xrayrestore.container.ContainerInteractionManager;
import fi.dy.masa.xrayrestore.event.AutoReconnectManager;
import fi.dy.masa.xrayrestore.event.HotkeyCallbacks;
import fi.dy.masa.xrayrestore.event.HotkeyInputHandler;
import fi.dy.masa.xrayrestore.gui.GuiConfigs;

public class InitHandler implements IInitializationHandler {
    @Override
    public void registerModHandlers() {
        ConfigManager.getInstance().registerConfigHandler(Reference.MOD_ID, new Configs());
        Registry.CONFIG_SCREEN.registerConfigScreenFactory(
                new ModInfo(Reference.MOD_ID, Reference.MOD_NAME, GuiConfigs::new));
        TickHandler.getInstance().registerClientTickHandler(AutoReconnectManager.getInstance());
        TickHandler.getInstance().registerClientTickHandler(ContainerInteractionManager.getInstance());

        InputEventHandler.getKeybindManager().registerKeybindProvider(new HotkeyInputHandler());
        HotkeyCallbacks.registerCallbacks();
    }
}
