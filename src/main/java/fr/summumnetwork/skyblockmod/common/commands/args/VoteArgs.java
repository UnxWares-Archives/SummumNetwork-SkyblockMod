package fr.summumnetwork.skyblockmod.common.commands.args;

import fr.summumnetwork.skyblockmod.common.commands.RadioCommand;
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

public class VoteArgs {
    public VoteArgs(PlayerEntity player, ArrayList<String> args, ArrayList<PlayerEntity> votePerPlayer, boolean votesAreOpen, Integer numberOfGoodVotes, Integer numberOfBadVotes) {
        if (args.size() == 1) {
            MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
            MessageUtil.send(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            MessageUtil.send(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            MessageUtil.send(player,"§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
            MessageUtil.send(player,"§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
            MessageUtil.send(player,"§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
            MessageUtil.send(player,"§6/radio setvote <id> §7-> §rPermet de lancer un vote");
            return;
        }
        if (votePerPlayer.contains(player)) {
            MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> §rTu as déjà voté pour cette musique !");
            return;
        }
        if (!votesAreOpen) {
            MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> §rAucun vote n'est en cours actuellement !");
            return;
        }
        switch (args.get(1)){
            case "yes" :
                votePerPlayer.add(player);
                numberOfGoodVotes = numberOfGoodVotes + 1;
                MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> §rVotre vote a bien été pris en compte !");
                break;
            case "no" :
                votePerPlayer.add(player);
                numberOfBadVotes = numberOfBadVotes + 1;
                MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> §rVotre vote a bien été pris en compte !");
                break;
            default :
                MessageUtil.send(player,"§6§lSummum§r§lNetwork §r§7-> §rRadio");
                MessageUtil.send(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                MessageUtil.send(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                MessageUtil.send(player,"§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                MessageUtil.send(player,"§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                MessageUtil.send(player,"§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                MessageUtil.send(player,"§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                break;
        }
    }
}
