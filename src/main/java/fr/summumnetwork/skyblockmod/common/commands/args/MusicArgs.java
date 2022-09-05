package fr.summumnetwork.skyblockmod.common.commands.args;

import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;

public class MusicArgs {
    public MusicArgs(PlayerEntity player, ArrayList<String> args) {
        MessageUtil.send(player, "MusicArgs");
    }
}
