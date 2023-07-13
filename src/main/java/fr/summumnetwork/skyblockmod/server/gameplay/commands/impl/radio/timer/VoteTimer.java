package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.timer;

import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.values.RadioValues;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import static java.util.concurrent.TimeUnit.SECONDS;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class VoteTimer {
    public static void init(ServerPlayerEntity player, Integer id, String title, String author, String path) {

        final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        final Runnable runnable = new Runnable() {
            int time = 901;

            public void run() {
                if(time > 0) {
                    time--;
                }
                if(time <= 0) {
                    RadioValues.votesAreOpen = false;
                    RadioDatabase.deleteLinesInTable("on-vote");
                    if (RadioValues.numberOfGoodVotes >= RadioValues.numberOfBadVotes) {
                        RadioDatabase.insert4ObjectInTable("request", "title", "author", "path", "number of votes", title, author, path, String.valueOf(RadioValues.numberOfGoodVotes));
                        for (ServerPlayerEntity players : Objects.requireNonNull(player.getServer()).getPlayerList().getPlayers()){
                            PlayerUtils.showInformationInChat(players, ServerResponses.END_GOOD_VOTE.getMessage() +RadioValues.numberOfGoodVotes+ TextFormatting.WHITE+"/"+TextFormatting.GOLD+RadioValues.numberOfBadVotes+TextFormatting.WHITE+") !");
                            RadioValues.votePerPlayer.remove(players);
                        }
                    } else {
                        for (ServerPlayerEntity players : Objects.requireNonNull(player.getServer()).getPlayerList().getPlayers()){
                            PlayerUtils.showInformationInChat(players, ServerResponses.END_BAD_VOTE.getMessage() +RadioValues.numberOfGoodVotes+TextFormatting.WHITE+"/"+TextFormatting.GOLD+RadioValues.numberOfBadVotes+TextFormatting.WHITE+") !");
                            RadioValues.votePerPlayer.remove(players);
                        }
                    }
                    RadioValues.musicTitle = "Aucun vote n'est en cours";
                    scheduler.shutdown();
                }
            }
        };
        scheduler.scheduleAtFixedRate(runnable, 0, 1, SECONDS);
    }
}
