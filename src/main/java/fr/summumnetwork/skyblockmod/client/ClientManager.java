package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.render.gui.ConvertScreen;
import fr.summumnetwork.skyblockmod.client.render.gui.CrateScreen;
import fr.summumnetwork.skyblockmod.core.init.ModContainers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.ModContainer;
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

    private static final RPCManager rpcManager = new RPCManager();

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        rpcManager.startRPC(Minecraft.getInstance());
    }

    private void clientSetup(FMLClientSetupEvent e) {
        KamiManager.loadModules();
        ScreenManager.register(ModContainers.CONVERT.get(), ConvertScreen::new);
        ScreenManager.register(ModContainers.CRATE.get(), CrateScreen::new);
    }
}
