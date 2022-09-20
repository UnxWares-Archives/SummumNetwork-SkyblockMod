package fr.summumnetwork.skyblockmod;

import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.setup.ClientSetup;
import fr.summumnetwork.skyblockmod.client.util.WindowUtils;
import fr.summumnetwork.skyblockmod.core.init.ModContainers;
import fr.summumnetwork.skyblockmod.core.init.ModItems;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.permissions.ModPermissions;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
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

    @OnlyIn(Dist.CLIENT)
    private static ClientManager clientManager;

    @OnlyIn(Dist.DEDICATED_SERVER)
    private static ServerManager serverManager;

    public SkyblockMod() {
        this.loadPreFML();
        this.loadFML();
        this.loadManagers();
    }

    private void loadPreFML() {
        KamiManager.register();
    }

    private void loadFML() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(bus);
        ModContainers.CONTAINERS.register(bus);

        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);

        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, fr.summumnetwork.skyblockmod.core.config.ModConfig.CLIENT_SPECS);
    }

    private void loadManagers() {
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            clientManager = new ClientManager();
            clientManager.init();
        });
        DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> () -> {
            serverManager = new ServerManager();
            serverManager.init();
        });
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
