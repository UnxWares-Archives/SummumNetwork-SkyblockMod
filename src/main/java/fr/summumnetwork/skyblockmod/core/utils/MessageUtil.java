package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;

public class MessageUtil {

    public static void send(PlayerEntity player, String message) {
        player.sendMessage((ITextComponent) new StringTextComponent(message), player.getUUID());
    }
}
