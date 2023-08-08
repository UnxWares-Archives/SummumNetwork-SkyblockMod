package fr.summumnetwork.skyblockmod.server;


import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerManager {

    private final GameplayManager gameplayManager = new GameplayManager();

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

        this.gameplayManager.init();
    }

    private void serverSetup(FMLDedicatedServerSetupEvent e) {

    }

    public static MinecraftServer getServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }

    public GameplayManager getGameplayManager() {
        return gameplayManager;
    }
}
