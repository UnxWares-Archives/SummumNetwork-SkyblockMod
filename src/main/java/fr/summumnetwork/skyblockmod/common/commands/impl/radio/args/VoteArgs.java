package fr.summumnetwork.skyblockmod.common.commands.impl.radio.args;

import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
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
            MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
            MessageUtils.send(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
            MessageUtils.send(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
            MessageUtils.send(player,"§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
            MessageUtils.send(player,"§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
            MessageUtils.send(player,"§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
            MessageUtils.send(player,"§6/radio setvote <id> §7-> §rPermet de lancer un vote");
            return;
        }
        if (votePerPlayer.contains(player)) {
            MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> §rTu as déjà voté pour cette musique !");
            return;
        }
        if (!votesAreOpen) {
            MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> §rAucun vote n'est en cours actuellement !");
            return;
        }
        switch (args.get(1)){
            case "yes" :
                votePerPlayer.add(player);
                numberOfGoodVotes = numberOfGoodVotes + 1;
                MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> §rVotre vote a bien été pris en compte !");
                break;
            case "no" :
                votePerPlayer.add(player);
                numberOfBadVotes = numberOfBadVotes + 1;
                MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> §rVotre vote a bien été pris en compte !");
                break;
            default :
                MessageUtils.send(player,"§6§lSummum§r§lNetwork §r§7-> §rRadio");
                MessageUtils.send(player,"§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                MessageUtils.send(player,"§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                MessageUtils.send(player,"§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                MessageUtils.send(player,"§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                MessageUtils.send(player,"§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                MessageUtils.send(player,"§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                break;
        }
    }
}
