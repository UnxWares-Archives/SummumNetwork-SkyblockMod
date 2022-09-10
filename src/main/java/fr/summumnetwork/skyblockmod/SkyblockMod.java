package fr.summumnetwork.skyblockmod;

import fr.summumnetwork.skyblockmod.client.setup.ClientSetup;
import fr.summumnetwork.skyblockmod.client.util.WindowUtils;
import fr.summumnetwork.skyblockmod.core.init.ModContainers;
import fr.summumnetwork.skyblockmod.core.init.ModItems;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.permissions.ModPermissions;
import fr.summumnetwork.skyblockmod.server.setup.ServerSetup;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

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

@Mod(SkyblockMod.MOD_ID)
public class SkyblockMod {

    public static final String MOD_ID = "summumskyblockmod";
    public static final Logger LOGGER = LogManager.getLogger();

    public SkyblockMod() {

        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(bus);
        ModContainers.CONTAINERS.register(bus);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {
        ModNetwork.init();
        ModPermissions.init();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        ClientSetup.init(event);
        WindowUtils.t.start();
    }

    private void serverSetup(final FMLDedicatedServerSetupEvent event) {
        ServerSetup.init(event);
    }
}
