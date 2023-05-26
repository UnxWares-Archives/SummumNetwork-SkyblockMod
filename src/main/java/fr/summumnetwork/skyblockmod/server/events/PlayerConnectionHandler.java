package fr.summumnetwork.skyblockmod.server.events;

import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerList;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class PlayerConnectionHandler {

    public static void handlePlayerConnection(PlayerEvent.PlayerLoggedInEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        MinecraftServer server = player.getServer();
        if (server == null) return;
        /*if (!IpDatabase.selectFromTable("pseudo", "ips").contains(player.getName().getString())){
            //Message de bienvenue
            //Création du truc dans autorisations
        }
        if (!IpDatabase.selectFromTablePerPlayer("ip","ips", player.getName().getString()).contains(player.getIpAddress())){
            IpDatabase.insert2ObjectInTable("ips", "pseudo", "ip", player.getName().getString(), player.getIpAddress());
        }*/
        PlayerList playerList = server.getPlayerList();
        for (PlayerEntity playerEntity : playerList.getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.GREEN + "+" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de rentrer dans le jeu !");
        }
    }

    public static void handlePlayerDisconnection(PlayerEvent.PlayerLoggedOutEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        MinecraftServer server = player.getServer();
        if (server == null) return;
        PlayerList playerList = server.getPlayerList();
        for (PlayerEntity playerEntity : playerList.getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.RED + "-" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de partir en voyage !");
        }
    }
}
