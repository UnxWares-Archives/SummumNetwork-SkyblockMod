package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.core.network.NetworkRegistry;
import fr.summumnetwork.skyblockmod.core.network.server.radio.SRadioVotePacket;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.timer.VoteTimer;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.values.RadioValues;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.PacketDistributor;

import java.sql.SQLException;
import java.util.Objects;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class RadioCommand extends CommandExecutor {

    public RadioCommand() {
        super("radio");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        NetworkRegistry.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SRadioVotePacket(RadioValues.musicTitle));
        return 0;
    }

    @CommandHandler(value = "vote", parameters = {CommandParameters.YES_OR_NO})
    public int handleVote(CommandContext<CommandSource> context, String arg){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if(player == null) return 1;
        if(!(arg.equals("yes")) && !(arg.equals("no"))){
            PlayerUtils.showInformationInChat(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
            PlayerUtils.showInformationInChat(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            PlayerUtils.showInformationInChat(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            return 0;
        }
        if (RadioValues.votePerPlayer.contains(player)) {
            PlayerUtils.showInformationInChat(player, ServerResponses.YOU_ALREADY_VOTE.getMessage());
            return 0;
        }
        if (!RadioValues.votesAreOpen) {
            PlayerUtils.showInformationInChat(player, ServerResponses.NO_VOTE.getMessage());
            return 0;
        }
        if (arg.equals("yes")) {
            RadioValues.votePerPlayer.add(player);
            RadioValues.numberOfGoodVotes = RadioValues.numberOfGoodVotes + 1;
            PlayerUtils.showInformationInChat(player, ServerResponses.VOTE_IS_GOOD.getMessage());
        } else {
            RadioValues.votePerPlayer.add(player);
            RadioValues.numberOfBadVotes = RadioValues.numberOfBadVotes + 1;
            PlayerUtils.showInformationInChat(player, ServerResponses.VOTE_IS_GOOD.getMessage());
        }
        return 0;
    }

    @CommandHandler(value = "setvote", parameters = {CommandParameters.INT})
    public int handleSetVote(CommandContext<CommandSource> context, Integer id){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        if(player == null) return 1;
        if(RadioValues.votesAreOpen){
            PlayerUtils.showInformationInChat(player, ServerResponses.VOTE_ON.getMessage());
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
                PlayerUtils.showInformationInChat(players, ServerResponses.START_VOTE.getMessage() + RadioValues.musicTitle);
                System.out.println(RadioValues.musicTitle);
            }
            VoteTimer.init(player, id, title, author, path);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
