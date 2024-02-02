package fr.summumnetwork.skyblockmod.server.gameplay.staff;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.listeners.handlers.MessagesEventHandler;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.play.server.SPlayerListItemPacket;
import net.minecraft.network.play.server.SPlayerListItemPacket.Action;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;

import java.util.List;

public class StaffManager {

    private final List<ServerPlayerEntity> staffModeEnablePlayers = Lists.newArrayList();

    public void setStaffMode(ServerPlayerEntity player){
        if (staffModeEnablePlayers.contains(player)){
            staffModeEnablePlayers.remove(player);
            player.setInvisible(false);
            sendPacketsOffVanish(player);
            MessagesEventHandler.handlePlayerConnection(player);
            return;
        }
        staffModeEnablePlayers.add(player);
        player.setInvisible(true);
        sendPacketsOnVanish(player);
        MessagesEventHandler.handlePlayerDisconnection(player);
    }

    public List<ServerPlayerEntity> getStaffModeEnablePlayers() {
        return staffModeEnablePlayers;
    }

    public void sendPacketsOnVanish(ServerPlayerEntity player) {
        List<ServerPlayerEntity> list = ServerManager.getServer().getPlayerList().getPlayers();

        player.refreshTabListName();

        for (ServerPlayerEntity players : list) {
            if (!players.equals(player) && !staffModeEnablePlayers.contains(players)) {
                players.connection.send(new SPlayerListItemPacket(Action.REMOVE_PLAYER, player));
            }
        }
    }

    public void sendPacketsOffVanish(ServerPlayerEntity player) {
        List<ServerPlayerEntity> list = ServerManager.getServer().getPlayerList().getPlayers();

        player.refreshTabListName();

        for (ServerPlayerEntity players : list) {
            if (!players.equals(player) && !staffModeEnablePlayers.contains(players)) {
                players.connection.send(new SPlayerListItemPacket(Action.ADD_PLAYER, player));
            }
        }
    }
}
