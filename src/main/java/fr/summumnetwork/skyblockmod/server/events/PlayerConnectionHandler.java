package fr.summumnetwork.skyblockmod.server.events;

import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.database.ip.IpDatabase;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerList;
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
            PlayerUtils.showInformation(playerEntity, player.getName().getString() + " vient de rejoindre le serveur");
        }
    }

    public static void handlePlayerDisconnection(PlayerEvent.PlayerLoggedOutEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        MinecraftServer server = player.getServer();
        if (server == null) return;
        PlayerList playerList = server.getPlayerList();
        for (PlayerEntity playerEntity : playerList.getPlayers()) {
            PlayerUtils.showInformation(playerEntity, player.getName().getString() + " vient de quitter le serveur");
        }
    }
}
