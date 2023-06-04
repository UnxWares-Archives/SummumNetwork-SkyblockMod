package fr.summumnetwork.skyblockmod.server;


import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.api.ModAPI;
import fr.summumnetwork.skyblockmod.server.gameplay.clearlag.ClearLagManager;
import fr.summumnetwork.skyblockmod.server.gameplay.crates.CrateManager;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerManager {

    private static final MinecraftServer server = ServerLifecycleHooks.getCurrentServer();

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

        SkyblockMod.getAizenModuleLoader().loadServerModules();

        ModDatabase.init();
        ModAPI.init();
        CrateManager.init();
        ClearLagManager.init();
    }

    private void serverSetup(FMLDedicatedServerSetupEvent e) {

    }

    public static MinecraftServer getServer() {
        return server;
    }
}
