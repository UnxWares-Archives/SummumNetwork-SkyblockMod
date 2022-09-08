package fr.summumnetwork.skyblockmod.common.commands.args;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;
import fr.summumnetwork.skyblockmod.server.database.SQLRequest;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.sql.ResultSet;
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

public class MusicArgs {
    public MusicArgs(PlayerEntity player, ArrayList<String> args, World world) {
        if(!world.isClientSide) {
            if (args.size() == 1) {
                MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
                MessageUtil.send(player, "§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                MessageUtil.send(player, "§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                MessageUtil.send(player, "§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                MessageUtil.send(player, "§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                MessageUtil.send(player, "§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                MessageUtil.send(player, "§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                return;
            }
            switch (args.get(1)) {
                case "list":
                    try {
                        ResultSet result = ModDatabase.performRequest("SELECT * FROM `list` WHERE id = 1");

                        try {
                            while (result.next()){
                                SkyblockMod.LOGGER.info("Title: " + result.getString("title") +
                                        " Author: " + result.getString("author") + " path " +
                                        result.getString("path") + " Date " + result.getString("added date"));
                            }
                        } catch (Exception e) {}

                    } catch (NullPointerException e) {
                        MessageUtil.send(player, MessageText.FEATURE_NOT_AVAILABLE);
                    }
                    break;
                case "on-vote":
                    try {
                        MessageUtil.send(player, String.valueOf(SQLRequest.selectFromTable("title", "on-vote")) + ", " + String.valueOf(SQLRequest.selectFromTable("author", "on-vote")) + ", " + String.valueOf(SQLRequest.selectFromTable("path", "on-vote")));
                    } catch (Exception e) {
                        MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucun vote !");
                    }
                    break;
                case "request":
                    try {
                        Integer tableSize = SQLRequest.selectFromTable("id", "request").size();
                        Integer startValue = Integer.parseInt(SQLRequest.selectFromTable("id", "request").get(0));
                        int count = 0;
                        while (count != tableSize) {
                            count = count + 1;
                            MessageUtil.send(player, String.valueOf(SQLRequest.selectFromTablePerID("id", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("title", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("author", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("path", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("date of vote", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("number of votes", "request", startValue + count - 1).get(0)));
                        }
                    } catch (Exception e) {
                        MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucune requête !");
                    }
                    break;
                default:
                    MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
                    MessageUtil.send(player, "§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                    MessageUtil.send(player, "§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                    MessageUtil.send(player, "§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                    MessageUtil.send(player, "§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                    MessageUtil.send(player, "§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                    MessageUtil.send(player, "§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                    break;
            }
        }
    }
}
