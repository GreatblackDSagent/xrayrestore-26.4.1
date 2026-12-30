package fi.dy.masa.xrayrestore;

import fi.dy.masa.malilib.event.InitializationHandler;
import fi.dy.masa.xrayrestore.compat.modmenu.ModMenuImpl;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Reference.MOD_ID, dist = Dist.CLIENT)
public class XrayRestore {
    public XrayRestore(ModContainer modContainer) {
        modContainer.registerExtensionPoint(IConfigScreenFactory.class, new ModMenuImpl().getModConfigScreenFactory());
        InitializationHandler.getInstance().registerInitializationHandler(new InitHandler());
    }
}
