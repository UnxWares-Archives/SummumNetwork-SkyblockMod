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
import net.minecraft.world.GameType;

import java.util.List;

public class StaffManager {

    private final List<ServerPlayerEntity> staffModeEnablePlayers = Lists.newArrayList();

    public void setStaffMode(ServerPlayerEntity player){
        if (staffModeEnablePlayers.contains(player)){
            staffModeEnablePlayers.remove(player);
            sendPacketsWhenVanish(player, Action.REMOVE_PLAYER);
            player.setInvisible(false);
            player.setGameMode(GameType.SURVIVAL);
            sendPacketsVanish(player, Action.ADD_PLAYER);
            MessagesEventHandler.handlePlayerConnection(player);
            return;
        }
        sendPacketsWhenVanish(player, Action.ADD_PLAYER);
        staffModeEnablePlayers.add(player);
        player.setInvisible(true);
        player.setGameMode(GameType.SPECTATOR);
        sendPacketsVanish(player, Action.REMOVE_PLAYER);
        MessagesEventHandler.handlePlayerDisconnection(player);
    }

    public List<ServerPlayerEntity> getStaffModeEnablePlayers() {
        return staffModeEnablePlayers;
    }

    public void sendPacketsVanish(ServerPlayerEntity player, Action action) {
        List<ServerPlayerEntity> list = ServerManager.getServer().getPlayerList().getPlayers();

        player.refreshTabListName();

        for (ServerPlayerEntity players : list) {
            if (!players.equals(player) && !staffModeEnablePlayers.contains(players)) {
                players.connection.send(new SPlayerListItemPacket(action, player));
            }
        }
    }

    public void sendPacketsAtConnection(ServerPlayerEntity player){
        player.refreshTabListName();

        for (ServerPlayerEntity players : staffModeEnablePlayers){
            player.connection.send(new SPlayerListItemPacket(Action.REMOVE_PLAYER, players));
        }
    }

    public void removeAtDisconnection(ServerPlayerEntity player){
        staffModeEnablePlayers.remove(player);
        player.setInvisible(false);
        player.setGameMode(GameType.SURVIVAL);
    }

    public void sendPacketsWhenVanish(ServerPlayerEntity player, Action action){
        player.refreshTabListName();

        for (ServerPlayerEntity players : staffModeEnablePlayers){
            player.connection.send(new SPlayerListItemPacket(action, players));
        }
    }
}
