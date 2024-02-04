package fr.summumnetwork.skyblockmod.server.gameplay.staff;

import fr.summumnetwork.skyblockmod.server.ServerManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;

public class MaintenanceManager {

    public void kickAllPlayers(){
        for (ServerPlayerEntity players : ServerManager.getServer().getPlayerList().getPlayers()){
            players.connection.disconnect(new TranslationTextComponent("maintenance.kick.message"));
        }
    }
}
