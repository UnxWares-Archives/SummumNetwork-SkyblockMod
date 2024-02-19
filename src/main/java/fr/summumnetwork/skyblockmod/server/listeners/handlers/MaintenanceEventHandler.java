package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;

public class MaintenanceEventHandler {

    public static void handleMaintenanceKick(ServerPlayerEntity player){
        if (SkyblockMod.getServerManager().getGameplayManager().getGameApiManager().getServerProfile().isMaintenance()) {
            player.connection.disconnect(new TranslationTextComponent("maintenance.kick.message"));
        }
    }
}
