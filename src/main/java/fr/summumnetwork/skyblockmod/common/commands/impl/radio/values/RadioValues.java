package fr.summumnetwork.skyblockmod.common.commands.impl.radio.values;

import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayList;

public class RadioValues {
    public static ArrayList<PlayerEntity> votePerPlayer = new ArrayList<>();
    public static boolean votesAreOpen = false;
    public static String musicTitle = "Aucun vote n'est en cours";
    public static Integer numberOfGoodVotes = 0;
    public static Integer numberOfBadVotes = 0;
}
