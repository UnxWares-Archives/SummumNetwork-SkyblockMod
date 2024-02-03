package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaRegisterPacket;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.StaffManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.event.entity.player.PlayerEvent;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class MessagesEventHandler {

    public static void handlePlayerConnection(ServerPlayerEntity player) {
        for (ServerPlayerEntity playerEntity : ServerManager.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.GREEN + "+" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de rentrer dans le jeu !");
        }
    }

    public static void handlePlayerDisconnection(ServerPlayerEntity player) {
        for (ServerPlayerEntity playerEntity : ServerManager.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.RED + "-" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de partir en voyage !");
        }
    }
}
