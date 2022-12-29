package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.text.StringTextComponent;

import java.util.UUID;

public class PlayerUtils {

    public static void showInformation(PlayerEntity player, String information) {
        player.sendMessage(new StringTextComponent(information), UUID.randomUUID());
    }
}
