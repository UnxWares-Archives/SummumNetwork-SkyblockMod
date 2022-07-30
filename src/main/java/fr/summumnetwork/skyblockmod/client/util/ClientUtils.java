package fr.summumnetwork.skyblockmod.client.util;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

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
public class ClientUtils {

    public final DiscordUtils discordUtils = new DiscordUtils();

    public void initClientSide() {
        SkyblockMod.LOGGER.info("Client side Initialization");

        discordUtils.init();
    }
}
