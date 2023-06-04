package fr.summumnetwork.skyblockmod;

import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.core.aizen.AizenModuleLoader;
import fr.summumnetwork.skyblockmod.core.init.BlocksRegistry;
import fr.summumnetwork.skyblockmod.core.init.ContainersRegistry;
import fr.summumnetwork.skyblockmod.core.init.ItemsRegistry;
import fr.summumnetwork.skyblockmod.core.init.TileEntitiesRegistry;
import fr.summumnetwork.skyblockmod.core.network.NetworkManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkRegistry;
import fr.summumnetwork.skyblockmod.core.permissions.PermissionsManager;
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
    public static final Boolean DEBUG_MODE = true;
    public static final Logger LOGGER = LogManager.getLogger();

    @OnlyIn(Dist.CLIENT)
    private static ClientManager clientManager;

    @OnlyIn(Dist.DEDICATED_SERVER)
    private static ServerManager serverManager;

    private static AizenModuleLoader aizenModuleLoader;

    public SkyblockMod() {
        this.loadPreFML();
        this.loadFML();
        this.loadManagers();
    }

    private void loadPreFML() {
        aizenModuleLoader = new AizenModuleLoader();
    }

    private void loadFML() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        ItemsRegistry.ITEMS.register(bus);
        BlocksRegistry.BLOCKS.register(bus);
        TileEntitiesRegistry.TILES.register(bus);
        ContainersRegistry.CONTAINERS.register(bus);

        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);

        //DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, fr.summumnetwork.skyblockmod.core.config.ModConfig.CLIENT_SPECS));
        //DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> () -> ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, fr.summumnetwork.skyblockmod.core.config.ModConfig.SERVER_SPECS));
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
        NetworkManager.registerPackets();
        NetworkRegistry.init();
        PermissionsManager.init();
    }

    public static AizenModuleLoader getAizenModuleLoader() {
        return aizenModuleLoader;
    }

    public static ClientManager getClientManager() {
        return clientManager;
    }

    public static ServerManager getServerManager() {
        return serverManager;
    }
}
