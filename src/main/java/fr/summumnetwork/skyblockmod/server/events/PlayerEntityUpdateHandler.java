package fr.summumnetwork.skyblockmod.server.events;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.event.entity.living.LivingEvent;

public class PlayerEntityUpdateHandler {

    private static final GameplayManager gameplayManager = SkyblockMod.getServerManager().getGameplayManager();

    public static void onUpdate(LivingEvent.LivingUpdateEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getEntity();

        gameplayManager.getAreaManager().checkPlayerArea(player);
    }
}
