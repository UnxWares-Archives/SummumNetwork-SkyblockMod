package fr.summumnetwork.skyblockmod.client.setup;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.util.DiscordUtils;
import fr.summumnetwork.skyblockmod.client.util.WindowUtils;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@OnlyIn(Dist.CLIENT)
public class ClientSetup {
    public static final DiscordUtils discordUtils = new DiscordUtils();
    public static final WindowUtils windowUtils = new WindowUtils();

    public static void init(FMLClientSetupEvent event) {
        SkyblockMod.LOGGER.info("Client side Initialization");

        discordUtils.init();
        windowUtils.init();
    }
}
