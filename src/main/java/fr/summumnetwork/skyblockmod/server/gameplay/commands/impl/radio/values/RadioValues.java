package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.values;

import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class RadioValues {
    public static ArrayList<PlayerEntity> votePerPlayer = new ArrayList<>();
    public static boolean votesAreOpen = false;
    public static String musicTitle = "Aucun vote n'est en cours";
    public static Integer numberOfGoodVotes = 0;
    public static Integer numberOfBadVotes = 0;
}
