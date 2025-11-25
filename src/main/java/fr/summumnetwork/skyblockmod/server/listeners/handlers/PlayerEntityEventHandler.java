package fr.summumnetwork.skyblockmod.server.listeners.handlers;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.event.entity.living.LivingEvent;

public class PlayerEntityEventHandler {


    public static void onUpdate(LivingEvent.LivingUpdateEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getEntity();
        /*gameplayManager.getAreaManager().checkPlayerArea(player);*/
    }
}
