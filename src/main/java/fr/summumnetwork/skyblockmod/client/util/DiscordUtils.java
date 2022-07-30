package fr.summumnetwork.skyblockmod.client.util;

import club.minnced.discord.rpc.DiscordEventHandlers;
import club.minnced.discord.rpc.DiscordRPC;
import club.minnced.discord.rpc.DiscordRichPresence;
import fr.summumnetwork.skyblockmod.core.utils.Constants;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.PlayerEntity;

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

public class DiscordUtils {

    private PlayerEntity player = Minecraft.getInstance().player;

    public void init() {

        DiscordRPC discord = DiscordRPC.INSTANCE;
        String applicationId = "949797525236383905";
        String steamId = "";

        DiscordEventHandlers handlers = new DiscordEventHandlers();
        discord.Discord_Initialize(applicationId, handlers, true, steamId);

        DiscordRichPresence presence = new DiscordRichPresence();
        presence.startTimestamp = System.currentTimeMillis() / 1000;
        presence.largeImageKey = "logo_1";
        presence.largeImageText = "SummumNetwork";
        presence.details = "Mode de jeu: Skyblock";
        presence.state = "En jeu";
        discord.Discord_UpdatePresence(presence);

        new Thread( () -> {
            try {

                if (Constants.IN_DEV) {
                    presence.state = "En dev";
                    discord.Discord_UpdatePresence(presence);
                } else {
                    presence.state = "En jeu";
                    discord.Discord_UpdatePresence(presence);
                }

                Thread.sleep(5000L);
            } catch (InterruptedException ignored) {}
        }, "Discrod-RPC-Thread").start();
    }
}
