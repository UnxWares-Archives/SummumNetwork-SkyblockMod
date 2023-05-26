package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.StringTextComponent;

import java.util.UUID;

public class PlayerUtils {
    public static void showInformationInChat(PlayerEntity player, String information) {
        player.sendMessage(new StringTextComponent(information), UUID.randomUUID());
    }

    public static void changeWorld(ServerPlayerEntity player, String world){
        if(!player.level.toString().contains(world)) {
            player.getServer().getCommands().performCommand(player.getServer().createCommandSourceStack(), "mv tp " + player.getName().getString() + " " + world);
        }
    }
}
