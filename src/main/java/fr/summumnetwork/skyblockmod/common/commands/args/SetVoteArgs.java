package fr.summumnetwork.skyblockmod.common.commands.args;

import fr.summumnetwork.skyblockmod.common.commands.timer.VoteTimer;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import fr.summumnetwork.skyblockmod.server.radio.database.RadioDatabase;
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
    public SetVoteArgs(PlayerEntity player, ArrayList<String> args, boolean votesAreOpen, Integer musicId, String musicTitle) {
        if (args.size() == 1) {
            MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> §rRadio");
            MessageUtil.send(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            MessageUtil.send(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            MessageUtil.send(player,"§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
            MessageUtil.send(player,"§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
            MessageUtil.send(player,"§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
            MessageUtil.send(player,"§6/radio setvote <id> §7-> §rPermet de lancer un vote");
            return;
        }
        if(votesAreOpen){
            MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> &rUn vote est déjà en cours !");
            return;
        }
        try {
            musicId = Integer.valueOf(args.get(1));
            musicTitle = String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", musicId).get(0)) + " - " + String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", musicId).get(0));
            votesAreOpen = true;
            new VoteTimer();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
