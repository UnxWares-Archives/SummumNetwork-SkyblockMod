package fr.summumnetwork.skyblockmod.core.utils;

import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.values.RadioValues;
import net.minecraft.util.text.TextFormatting;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum ServerResponses {

    MISSING_PERMISSIONS("Vous n'avez pas la permission !"),
    DONT_USE_HERE("Vous ne pouvez pas utiliser ceci dans cette \" + TextFormatting.GOLD + \"\" + TextFormatting.BOLD +  \"zone \" + TextFormatting.WHITE + \"!"),
    DONT_HAVE_ITEM("Vous ne pouvez pas avoir ceci dans votre " + TextFormatting.GOLD + "" + TextFormatting.BOLD + "inventaire " + TextFormatting.WHITE + "!"),
    DONT_PVP_HERE("Vous ne pouvez pas " + TextFormatting.GOLD + "" + TextFormatting.BOLD + "pvp " + TextFormatting.WHITE + "ici !"),
    FEATURE_NOT_AVAILABLE("Cette fonctionnalité n'est pas disponible"),
    ITEM_SMELT("L'item a été cuit !"),
    ITEM_CANNOT_BE_SMELT("L'item ne peut être cuit !"),
    SET_GAMEMODE("Vous venez de passer en mode " + TextFormatting.GOLD),
    NO_GAMEMODE_SET("Veuillez choisir votre mode : \n"+TextFormatting.GOLD+"0"+TextFormatting.WHITE+" -> Survie\n"+TextFormatting.GOLD+"1"+TextFormatting.WHITE+" -> Créatif\n"+TextFormatting.GOLD+"2"+TextFormatting.WHITE+" -> Aventure\n"+TextFormatting.GOLD+"3"+TextFormatting.WHITE+" -> Spectateur"),
    SPAWNER_GIVE("Vous venez de reçevoir le spawner à "+ TextFormatting.GOLD),
    NO_SPAWNER_SET("Vous devez entrer un spawner de la liste !"),
    SET_WARP("Vous venez de définir le warp "+ TextFormatting.GOLD),
    WARP_LIST("Voici la liste des warps :"+ TextFormatting.GOLD),
    NO_WARP_EXIST("Le warp"+ TextFormatting.GOLD),
    WARP_TELEPORT("Vous venez d'être téléporté au warp "+ TextFormatting.GOLD),
    NO_WARP_SELECTED("Vous n'avez mis aucun warp de destination, faites "+ TextFormatting.GOLD + "/warp list "+TextFormatting.WHITE + "pour avoir la liste des warps"),
    SET_HOME("Vous venez de définir l'home "+ TextFormatting.GOLD),
    HOME_LIST("Voici la liste de vos homes :"+ TextFormatting.GOLD),
    NO_HOME_EXIST("L'home "+ TextFormatting.GOLD),
    HOME_TELEPORT("Vous venez d'être téléporté a l'home "+ TextFormatting.GOLD),
    NO_HOME_SELECTED("Vous n'avez mis aucun home de destination, faites "+ TextFormatting.GOLD + "/home list "+TextFormatting.WHITE + "pour avoir la liste des homes"),
    INCORRECT_BLOCK("Le bloc désigné est incorrect !"),
    VOTE_IS_GOOD("Votre vote a bien été pris en compte !"),
    NO_VOTE("Aucun vote n'est en cours actuellement !"),
    YOU_ALREADY_VOTE("Tu as déjà voté pour cette musique !"),
    VOTE_ON("Un vote est déjà en cours !"),
    START_VOTE("Vous pouvez désormais voter pour : " + TextFormatting.GOLD),
    END_GOOD_VOTE("La musique " +TextFormatting.GOLD + RadioValues.musicTitle + TextFormatting.WHITE +" sera diffusée prochainement sur la radio (Ratio : "+TextFormatting.GOLD),
    END_BAD_VOTE("La musique " +TextFormatting.GOLD + RadioValues.musicTitle + TextFormatting.WHITE +" ne sera pas diffusée sur la radio (Ratio : "+TextFormatting.GOLD),
    DATABASE_INACCESSIBLE("La base de donnée est inaccessible !"),
    SPAWN_SET("La position du spawn a bien été défini !"),
    SPAWN_TELEPORT("Vous venez d'être téléporté au spawn !"),
    ;

    private final String message;
    ServerResponses(String message) {
        String PREFIX = TextFormatting.GOLD + "" + TextFormatting.BOLD + "Summum" + TextFormatting.WHITE + "" + TextFormatting.BOLD + "Network " + TextFormatting.GRAY + "-> " + TextFormatting.WHITE;
        this.message = PREFIX + message;
    }

    public String getMessage() {
        return message;
    }
}
