package fr.summumnetwork.skyblockmod.common.commands.radio.args;

import fr.summumnetwork.skyblockmod.common.commands.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.common.commands.radio.timer.VoteTimer;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.server.clearlag.ClearLagTimer;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;
import net.minecraft.entity.player.PlayerEntity;

import java.sql.SQLException;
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

public class SetVoteArgs {
    public SetVoteArgs(RadioCommand radioCommand, PlayerEntity player, ArrayList<String> args) {
        if (args.size() == 1) {
            MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> §rRadio");
            MessageUtils.send(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            MessageUtils.send(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            MessageUtils.send(player,"§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
            MessageUtils.send(player,"§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
            MessageUtils.send(player,"§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
            MessageUtils.send(player,"§6/radio setvote <id> §7-> §rPermet de lancer un vote");
            return;
        }
        if(radioCommand.votesAreOpen){
            MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> &rUn vote est déjà en cours !");
            return;
        }
        try {
            radioCommand.musicId = Integer.valueOf(args.get(1));
            radioCommand.musicTitle = String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", radioCommand.musicId).get(0)) + " - " + String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", radioCommand.musicId).get(0));
            radioCommand.votesAreOpen = true;
            VoteTimer.init(player, radioCommand, args);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
