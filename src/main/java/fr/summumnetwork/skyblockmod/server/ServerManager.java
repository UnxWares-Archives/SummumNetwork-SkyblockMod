package fr.summumnetwork.skyblockmod.server;


import fr.summumnetwork.skyblockmod.server.api.ModAPI;
import fr.summumnetwork.skyblockmod.server.crates.CrateManager;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerManager {

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::serverSetup);

        ModDatabase.init();
        ModAPI.init();
        CrateManager.init();
    }

    private void serverSetup(FMLDedicatedServerSetupEvent e) {

    }
}
