package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.render.font.FontManager;
import fr.summumnetwork.skyblockmod.client.render.gui.ConvertScreen;
import fr.summumnetwork.skyblockmod.core.init.ContainersRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

@OnlyIn(Dist.CLIENT)
public class ClientManager {
    private static boolean isClientInitialized = false;
    private final RPCManager rpcManager = new RPCManager();
    private static FontManager fontManager;

    public static void prepareClientInitialisation() {
        fontManager = new FontManager("Segoe UI.ttf", 128, FontManager.Lang.FR, true, 0.0f, 10.0f, 0.0f);
    }

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        this.rpcManager.startRPC(Minecraft.getInstance());
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> KamiManager::register);
    }

    private void clientSetup(FMLClientSetupEvent e) {
        //KamiManager.loadModules();
        ScreenManager.register(ContainersRegistry.CONVERT.get(), ConvertScreen::new);
    }

    public static boolean isClientInitialized() {
        return isClientInitialized;
    }

    public static void setClientInitialized(boolean clientInitialized) {
        isClientInitialized = clientInitialized;
    }

    public static FontManager getFontManager() {
        return fontManager;
    }
}
