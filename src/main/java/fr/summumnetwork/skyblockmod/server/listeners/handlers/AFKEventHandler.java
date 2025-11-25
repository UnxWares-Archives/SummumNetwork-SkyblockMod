package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.listeners.events.PlayerMoveEvent;
import fr.summumnetwork.skyblockmod.server.listeners.events.PlayerStayEvent;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

public class AFKEventHandler {

    private static Map<ServerPlayerEntity, Integer> time = Maps.newHashMap();

    public static void handlePlayerAFKConnection(ServerPlayerEntity player) {
        time.put(player, 0);
    }

    public static void handlePlayerAFKDisconnection(ServerPlayerEntity player) {
        time.remove(player);
    }

    public static void handlePlayerAFKMove(ServerPlayerEntity player) {
        if (!time.containsKey(player)) {
            time.put(player, 0);
            return;
        }
        if (time.get(player) != 0) {
            time.replace(player, 0);
        }
    }

    public static void handlePlayerAFKStay(ServerPlayerEntity player){
        if(time.get(player) >= 12000) {
            if (time.get(player) < 13000) {
                //SkyblockMod.getServerManager().getGameplayManager().getAfkLocationsManager().teleportAtAFK(player);
                time.replace(player, 13000);
            }
            return;
        }
        //if (SkyblockMod.getServerManager().getGameplayManager().getStaffManager().getStaffModeEnablePlayers().contains(player))return;
        time.replace(player, time.get(player) + 1);
    }

    public static void setTime(ServerPlayerEntity player, Integer newTime) {
        time.replace(player, newTime);
    }
}
