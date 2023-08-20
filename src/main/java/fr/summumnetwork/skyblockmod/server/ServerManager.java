package fr.summumnetwork.skyblockmod.server;


import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.config.ConfigManager;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.event.server.FMLServerStoppingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerManager {

    private final ConfigManager configManager = new ConfigManager();
    private final GameplayManager gameplayManager = new GameplayManager();

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

        this.configManager.loadServerConfig();
        this.gameplayManager.init();
    }

    private void serverSetup(final FMLDedicatedServerSetupEvent e) {

    }

    private void serverStopping(final FMLServerStoppingEvent e) {
        this.getGameplayManager().shutdown();
        SkyblockMod.getSchedulerManager().shutdown();
    }

    public static MinecraftServer getServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public GameplayManager getGameplayManager() {
        return gameplayManager;
    }
}
