package fr.summumnetwork.skyblockmod.common.commands.args;

import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;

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

public class MusicArgs {
    public MusicArgs(PlayerEntity player, ArrayList<String> args) {
        MessageUtil.send(player, "MusicArgs");
    }
}
