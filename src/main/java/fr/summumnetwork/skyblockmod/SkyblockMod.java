package fr.summumnetwork.skyblockmod;

import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.core.aizen.AizenModuleLoader;
import fr.summumnetwork.skyblockmod.core.registries.BlocksRegistry;
import fr.summumnetwork.skyblockmod.core.registries.ContainersRegistry;
import fr.summumnetwork.skyblockmod.core.registries.ItemsRegistry;
import fr.summumnetwork.skyblockmod.core.registries.TileEntitiesRegistry;
import fr.summumnetwork.skyblockmod.core.network.NetworkManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkRegistry;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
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
