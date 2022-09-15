package fr.summumnetwork.skyblockmod.common.commands.radio.args;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;
import fr.summumnetwork.skyblockmod.server.radio.database.RadioDatabase;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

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
                MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
                MessageUtils.send(player, "§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                MessageUtils.send(player, "§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                MessageUtils.send(player, "§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                MessageUtils.send(player, "§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                MessageUtils.send(player, "§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                MessageUtils.send(player, "§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                return;
            }
            switch (args.get(1)) {
                case "list":
                    try {
                        Integer tableSize = RadioDatabase.selectFromTable("id", "list").size();
                        Integer startValue = Integer.parseInt(RadioDatabase.selectFromTable("id", "list").get(0));
                        int count = 0;
                        while (count != tableSize) {
                            count = count + 1;
                            MessageUtils.send(player, String.valueOf(RadioDatabase.selectFromTablePerID("id", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("path", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("added date", "list", startValue + count - 1).get(0)));
                        }
                    } catch (Exception e) {
                        MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucune musique de disponible !");
                    }
                    break;
                case "on-vote":
                    try {
                        MessageUtils.send(player, String.valueOf(RadioDatabase.selectFromTable("title", "on-vote")) + ", " + String.valueOf(RadioDatabase.selectFromTable("author", "on-vote")) + ", " + String.valueOf(RadioDatabase.selectFromTable("path", "on-vote")));
                    } catch (Exception e) {
                        MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucun vote !");
                    }
                    break;
                case "request":
                    SkyblockMod.LOGGER.info(ModDatabase.databaseExist(RadioDatabase.class));
                    try {
                        Integer tableSize = RadioDatabase.selectFromTable("id", "request").size();
                        Integer startValue = Integer.parseInt(RadioDatabase.selectFromTable("id", "request").get(0));
                        int count = 0;
                        while (count != tableSize) {
                            count = count + 1;
                            MessageUtils.send(player, String.valueOf(RadioDatabase.selectFromTablePerID("id", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("title", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("author", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("path", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("date of vote", "request", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("number of votes", "request", startValue + count - 1).get(0)));
                        }
                    } catch (Exception e) {
                        MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucune requête !");
                    }
                    break;
                default:
                    MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
                    MessageUtils.send(player, "§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                    MessageUtils.send(player, "§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                    MessageUtils.send(player, "§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                    MessageUtils.send(player, "§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                    MessageUtils.send(player, "§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                    MessageUtils.send(player, "§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                    break;
            }
        }
    }
}
