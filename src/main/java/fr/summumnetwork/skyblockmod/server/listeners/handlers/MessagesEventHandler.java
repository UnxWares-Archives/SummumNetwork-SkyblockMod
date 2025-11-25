package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.basemod.common.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerProxy;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class MessagesEventHandler {

    public static void handlePlayerConnection(ServerPlayerEntity player) {
        for (ServerPlayerEntity playerEntity : ServerProxy.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.sendChatMessage(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.GREEN + "+" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de rentrer dans le jeu !");
        }
    }

    public static void handlePlayerDisconnection(ServerPlayerEntity player) {
        for (ServerPlayerEntity playerEntity : ServerProxy.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.sendChatMessage(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.RED + "-" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de partir en voyage !");
        }
    }
}
