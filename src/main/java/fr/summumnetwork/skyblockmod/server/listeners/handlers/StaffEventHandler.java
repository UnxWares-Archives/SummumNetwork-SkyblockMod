package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.StaffManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;

public class StaffEventHandler {
    private static final StaffManager staffManager = SkyblockMod.getServerManager().getGameplayManager().getStaffManager();

    public static void handleStaffPickupItem(EntityItemPickupEvent event){
        ServerPlayerEntity player = (ServerPlayerEntity) event.getPlayer();
        if (staffManager.getStaffModeEnablePlayers().contains(player)) event.setCanceled(true);
    }

    public static void handleStaffDisconnection(ServerPlayerEntity player){
        if (staffManager.getStaffModeEnablePlayers().contains(player)) staffManager.removeAtDisconnection(player);
    }

    public static void handlePlayerConnection(ServerPlayerEntity player){
        staffManager.sendPacketsAtConnection(player);
    }
}
