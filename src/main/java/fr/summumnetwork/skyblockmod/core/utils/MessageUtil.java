package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class MessageUtil {

    public static void send(PlayerEntity player, String message) {
        player.sendMessage((ITextComponent) new StringTextComponent(message), player.getUUID());
    }
}
