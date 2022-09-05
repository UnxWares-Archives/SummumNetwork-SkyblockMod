package fr.summumnetwork.skyblockmod.core.init;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.util.DiscordUtils;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ClientSetup {
    public static final DiscordUtils discordUtils = new DiscordUtils();

    public static void init() {
        SkyblockMod.LOGGER.info("Client side Initialization");

        discordUtils.init();
    }
}
