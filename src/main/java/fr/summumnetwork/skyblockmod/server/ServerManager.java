package fr.summumnetwork.skyblockmod.server;


import fr.summumnetwork.skyblockmod.server.api.ModAPI;
import fr.summumnetwork.skyblockmod.server.clearlag.ClearLagManager;
import fr.summumnetwork.skyblockmod.server.crates.CrateManager;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.LogicalSidedProvider;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerManager {

    private static MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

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
