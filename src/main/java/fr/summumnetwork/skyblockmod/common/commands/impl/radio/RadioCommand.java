package fr.summumnetwork.skyblockmod.common.commands.impl.radio;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.common.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.timer.VoteTimer;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.server.radio.SRadioVotePacket;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.fml.network.PacketDistributor;

import java.sql.SQLException;
import java.util.Objects;

public class RadioCommand extends CommandExecutor {

    public RadioCommand() {super("radio");}

    @CommandHandler
    public int handle(CommandContext<CommandSource> context){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SRadioVotePacket(RadioValues.musicTitle));
        return 0;
    }

    @CommandHandler(value = "vote", parameters = {CommandParameters.YES_OR_NO})
    public int handleVote(CommandContext<CommandSource> context, String arg){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if(player == null) return 1;
        if(!(arg.equals("yes")) && !(arg.equals("no"))){
            PlayerUtils.showInformation(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
            PlayerUtils.showInformation(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            PlayerUtils.showInformation(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            return 0;
        }
        if (RadioValues.votePerPlayer.contains(player)) {
            PlayerUtils.showInformation(player, ServerResponses.YOU_ALREADY_VOTE.getMessage());
            return 0;
        }
        if (!RadioValues.votesAreOpen) {
            PlayerUtils.showInformation(player, ServerResponses.NO_VOTE.getMessage());
            return 0;
        }
        if(arg.equals("yes")){
            RadioValues.votePerPlayer.add(player);
            RadioValues.numberOfGoodVotes = RadioValues.numberOfGoodVotes + 1;
            PlayerUtils.showInformation(player, ServerResponses.VOTE_IS_GOOD.getMessage());
        }
        else {
            RadioValues.votePerPlayer.add(player);
            RadioValues.numberOfBadVotes = RadioValues.numberOfBadVotes + 1;
            PlayerUtils.showInformation(player, ServerResponses.VOTE_IS_GOOD.getMessage());
        }
        return 0;
    }

    @CommandHandler(value = "setvote", parameters = {CommandParameters.INT})
    public int handleSetVote(CommandContext<CommandSource> context, Integer id){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if(player == null) return 1;
        if(RadioValues.votesAreOpen){
            MessageUtils.send(player, ServerResponses.VOTE_ON.getMessage());
            return 0;
        }
        try {
            RadioValues.numberOfGoodVotes = 0;
            RadioValues.numberOfBadVotes = 0;
            RadioDatabase.deleteLinesInTable("on-vote");
            String title = String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", id).get(0));
            String author = String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", id).get(0));
            String path = String.valueOf(RadioDatabase.selectFromTablePerID("path", "list", id).get(0));
            RadioDatabase.insert3ObjectInTable("on-vote", "title", "author", "path", title, author, path);
            RadioValues.musicTitle = title + " - " + author;
            RadioValues.votesAreOpen = true;
            for (ServerPlayerEntity players : Objects.requireNonNull(player.getServer()).getPlayerList().getPlayers()){
                PlayerUtils.showInformation(players, ServerResponses.START_VOTE.getMessage() + RadioValues.musicTitle);
                System.out.println(RadioValues.musicTitle);
            }
            VoteTimer.init(player, id, title, author, path);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
