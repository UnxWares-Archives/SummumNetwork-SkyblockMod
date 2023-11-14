package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.Util;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;

import java.util.UUID;

public class PlayerUtils {
    @Deprecated
    public static void showInformationInChat(PlayerEntity player, String information) {
        player.sendMessage(new StringTextComponent(information), UUID.randomUUID());
    }
    public static void showInformationInChat(PlayerEntity player, ITextComponent information) {
        player.sendMessage(information, Util.NIL_UUID);
    }
}
