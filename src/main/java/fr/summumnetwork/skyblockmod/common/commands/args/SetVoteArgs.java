package fr.summumnetwork.skyblockmod.common.commands.args;

import com.mojang.brigadier.Message;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;

public class SetVoteArgs {
    public SetVoteArgs(PlayerEntity player, ArrayList<String> args) {
        MessageUtil.send(player, "SetVoteArgs");
    }
}
