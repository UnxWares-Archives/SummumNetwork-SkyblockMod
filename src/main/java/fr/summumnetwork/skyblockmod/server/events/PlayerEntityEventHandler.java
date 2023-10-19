package fr.summumnetwork.skyblockmod.server.events;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.event.entity.living.LivingEvent;

import java.util.Map;

public class PlayerEntityEventHandler {

    private static final GameplayManager gameplayManager = SkyblockMod.getServerManager().getGameplayManager();
    private static final Map<ServerPlayerEntity, Vector3d> playerPositions = Maps.newHashMap();


    public static void onUpdate(LivingEvent.LivingUpdateEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getEntity();

        /* On move verifications */
        if (!playerPositions.containsKey(player)) playerPositions.put(player, new Vector3d(player.getX(), player.getY(), player.getZ()));
        playerPositions.replace(player, new Vector3d(player.getX(), player.getY(), player.getZ()));

        if (player.getX() != playerPositions.get(player).x || player.getY() != playerPositions.get(player).y || player.getZ() != playerPositions.get(player).z) {
            onMove(player);
        }
        //gameplayManager.getAreaManager().checkPlayerArea(player);
    }

    private static void onMove(ServerPlayerEntity player) {
        gameplayManager.getAreaManager().checkPlayerArea(player);
    }
}
