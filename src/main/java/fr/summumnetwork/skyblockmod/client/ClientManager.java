package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.util.DiscordUtils;
import fr.summumnetwork.skyblockmod.client.util.WindowUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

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

@OnlyIn(Dist.CLIENT)
public class ClientManager {

    public static final DiscordUtils discordUtils = new DiscordUtils();
    public static final WindowUtils windowUtils = new WindowUtils();

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        discordUtils.init();
        windowUtils.init();

        WindowUtils.t.start();
        KamiManager.loadModules();
    }

    private void clientSetup(FMLClientSetupEvent e) {

    }
}
