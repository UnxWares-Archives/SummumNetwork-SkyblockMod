package fr.summumnetwork.skyblockmod.common.commands.impl.radio.timer;

import fr.summumnetwork.skyblockmod.common.commands.impl.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;
import net.minecraft.entity.player.PlayerEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import static java.util.concurrent.TimeUnit.SECONDS;

public class VoteTimer {
    public static void init(PlayerEntity player, RadioCommand radioCommand, ArrayList<String> args) {

        final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        final Runnable runnable = new Runnable() {
            int time = 31;

            public void run() {
                if(time > 901) {
                    time--;
                }
                if(time == 900){
                    for (PlayerEntity players : player.getServer().getPlayerList().getPlayers()){
                        MessageUtils.send(players,"§6§lSummum§r§lNetwork §r§7-> §rVous pouvez désormais voter pour : " + radioCommand.musicTitle);
                    }
                    try {
                        String title = String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", radioCommand.musicId).get(0));
                        String author = String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", radioCommand.musicId).get(0));
                        String path = String.valueOf(RadioDatabase.selectFromTablePerID("path", "list", radioCommand.musicId).get(0));
                        RadioDatabase.insert3ObjectInTable("on-vote", "title", "author", "path", title, author, path);
                    }catch (SQLException e){
                        e.printStackTrace();
                    }
                }
                if(time <= 0) {
                    radioCommand.votesAreOpen = false;
                    for (PlayerEntity players : player.getServer().getPlayerList().getPlayers()) {
                        MessageUtils.send(players, "§6§lSummum§r§lNetwork §r§7-> §rLe vote pour la musique " + radioCommand.musicTitle + " est clos !");
                        if (radioCommand.votePerPlayer.contains(players)) {
                            radioCommand.votePerPlayer.remove(players);
                        }
                    }
                    if (radioCommand.numberOfGoodVotes >= radioCommand.numberOfBadVotes) {
                        try {
                            RadioDatabase.deleteLinesInTable("on-vote");
                            String title = String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", radioCommand.musicId).get(0));
                            String author = String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", radioCommand.musicId).get(0));
                            String path = String.valueOf(RadioDatabase.selectFromTablePerID("path", "list", radioCommand.musicId).get(0));
                            RadioDatabase.insert4ObjectInTable("request", "title", "author", "path", "number of votes", title, author, path, String.valueOf(radioCommand.numberOfGoodVotes));
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    } else {
                        for (PlayerEntity players : player.getServer().getPlayerList().getPlayers()){
                            MessageUtils.send(players, "§6§lSummum§r§lNetwork §r§7-> §rLa musique " + radioCommand.musicTitle + " ne sera pas diffusée sur la radio car trop de joueurs ont voté contre !");
                        }
                    }
                    radioCommand.musicTitle = " ";
                    radioCommand.musicId = 0;
                    radioCommand.numberOfGoodVotes = 0;
                    radioCommand.numberOfBadVotes = 0;
                    scheduler.shutdown();
                }
            }
        };
        scheduler.scheduleAtFixedRate(runnable, 0, 1, SECONDS);
    }
}
