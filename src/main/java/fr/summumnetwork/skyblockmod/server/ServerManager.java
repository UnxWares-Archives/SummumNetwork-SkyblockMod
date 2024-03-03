package fr.summumnetwork.skyblockmod.server;


import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.config.ConfigManager;
import fr.summumnetwork.skyblockmod.server.enums.ServerFeatures;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.event.server.FMLServerStoppingEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

import java.util.List;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerManager {

    private final ConfigManager configManager;
    private final GameplayManager gameplayManager;
    private final List<ServerFeatures> enabledFeatures;

    public ServerManager() {
        this.configManager = new ConfigManager();
        this.gameplayManager = new GameplayManager();
        this.enabledFeatures = Lists.newArrayList();
    }

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

        this.configManager.loadServerConfig();

        this.enabledFeatures.addAll(this.configManager.getServerConfig().getFeatures());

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

    public List<ServerFeatures> getEnabledFeatures() {
        return enabledFeatures;
    }
    public boolean isFeatureEnabled(ServerFeatures feature) {
        return this.enabledFeatures.contains(feature);
    }
}
