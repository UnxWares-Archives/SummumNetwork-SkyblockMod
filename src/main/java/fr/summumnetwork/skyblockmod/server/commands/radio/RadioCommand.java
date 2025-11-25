package fr.summumnetwork.skyblockmod.server.commands.radio;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.basemod.common.utils.PlayerUtils;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.commands.radio.values.RadioValues;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class RadioCommand extends CommandExecutor {

    public RadioCommand() {
        super("radio");
    }

    public int handle(CommandContext<CommandSource> context) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        //NetworkRegistry.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SRadioVotePacket(RadioValues.musicTitle));
        return 0;
    }

    public int handleVote(CommandContext<CommandSource> context, String arg){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if(player == null) return 1;
        if(!(arg.equals("yes")) && !(arg.equals("no"))){
            PlayerUtils.sendChatMessage(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
            PlayerUtils.sendChatMessage(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            PlayerUtils.sendChatMessage(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            return 0;
        }
        if (RadioValues.votePerPlayer.contains(player)) {
            PlayerUtils.sendChatMessage(player, "vote");
            return 0;
        }
        if (!RadioValues.votesAreOpen) {
            PlayerUtils.sendChatMessage(player, "no vote");
            return 0;
        }
        if (arg.equals("yes")) {
            RadioValues.votePerPlayer.add(player);
            RadioValues.numberOfGoodVotes = RadioValues.numberOfGoodVotes + 1;
            PlayerUtils.sendChatMessage(player, "ServerResponses.VOTE_IS_GOOD.getMessage()");
        } else {
            RadioValues.votePerPlayer.add(player);
            RadioValues.numberOfBadVotes = RadioValues.numberOfBadVotes + 1;
            PlayerUtils.sendChatMessage(player, "ServerResponses.VOTE_IS_GOOD.getMessage()");
        }
        return 0;
    }

    public int handleSetVote(CommandContext<CommandSource> context, Integer id){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        return 0;
    }
}
