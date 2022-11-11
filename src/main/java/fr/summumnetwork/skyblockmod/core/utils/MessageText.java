package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.util.text.TextFormatting;
import org.lwjgl.system.CallbackI;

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

public class MessageText {

    public static final String PREFIX = TextFormatting.GOLD + "" + TextFormatting.BOLD + "Summum" + TextFormatting.WHITE + "" + TextFormatting.BOLD + "Network " + TextFormatting.GRAY + "-> " + TextFormatting.WHITE;

    //BASIC OR REGIONAL MESSAGES
    public static final String HAVE_NOT_PERM = PREFIX + "Vous n'avez pas la permission !";
    public static final String DONT_USE_HERE = PREFIX + "Vous ne pouvez pas utiliser ceci dans cette " + TextFormatting.GOLD + "" + TextFormatting.BOLD +  "zone " + TextFormatting.WHITE + "!";
    public static final String DONT_HAVE_ITEM = PREFIX + "Vous ne pouvez pas avoir ceci dans votre " + TextFormatting.GOLD + "" + TextFormatting.BOLD +  "inventaire " + TextFormatting.WHITE + "!";
    public static final String DONT_PVP_HERE = PREFIX + "Vous ne pouvez pas " + TextFormatting.GOLD + "" + TextFormatting.BOLD +  "pvp " + TextFormatting.WHITE + "ici !";
    public static final String FEATURE_NOT_AVAILABLE = PREFIX + "Cette fonctionnalité n'est pas disponible";
    //FURNACE COMMAND MESSAGES
    public static final String ITEM_SMELT = PREFIX + "L'item a été cuit !";
    public static final String ITEM_CANNOT_BE_SMELT = PREFIX + "L'item ne peut être cuit !";
    public static final String SET_GAMEMODE = PREFIX + "Vous venez de passer en mode " + TextFormatting.GOLD;
    public static final String NO_GAMEMODE_SET = PREFIX + "Veuillez choisir votre mode : \n"+TextFormatting.GOLD+"0"+TextFormatting.WHITE+" -> Survie\n"+TextFormatting.GOLD+"1"+TextFormatting.WHITE+" -> Créatif\n"+TextFormatting.GOLD+"2"+TextFormatting.WHITE+" -> Aventure\n"+TextFormatting.GOLD+"3"+TextFormatting.WHITE+" -> Spectateur";
    public static final String SPAWNER_GIVE = PREFIX + "Vous venez de reçevoir le spawner à "+ TextFormatting.GOLD;
    public static final String NO_SPAWNER_SET = PREFIX + "Vous devez entrer un spawner de la liste !";
    public static final String SET_WARP = PREFIX + "Vous venez de définir le warp "+ TextFormatting.GOLD;
    public static final String NO_SET_WARP_SET = PREFIX + "Vous devez entrez le nom du warp !";
    public static final String WARP_LIST = PREFIX + "Voici la liste des warps :"+ TextFormatting.GOLD;
    public static final String NO_WARP_EXIST = PREFIX + "Le warp"+ TextFormatting.GOLD;
    public static final String WARP_TELEPORT = PREFIX + "Vous venez d'être téléporté au warp "+ TextFormatting.GOLD;
    public static final String NO_WARP_SELECTED = PREFIX + "Vous n'avez mis aucun warp de destination, faites "+ TextFormatting.GOLD + "/warp list "+TextFormatting.WHITE + "pour avoir la liste des warps";
    public static final String SET_HOME = PREFIX + "Vous venez de définir l'home "+ TextFormatting.GOLD;
    public static final String NO_SET_HOME_SET = PREFIX + "Vous devez entrez le nom de votre home !";
    public static final String HOME_LIST = PREFIX + "Voici la liste de vos homes :"+ TextFormatting.GOLD;
    public static final String NO_HOME_EXIST = PREFIX + "L'home "+ TextFormatting.GOLD;
    public static final String HOME_TELEPORT = PREFIX + "Vous venez d'être téléporté a l'home "+ TextFormatting.GOLD;
    public static final String NO_HOME_SELECTED = PREFIX + "Vous n'avez mis aucun home de destination, faites "+ TextFormatting.GOLD + "/home list "+TextFormatting.WHITE + "pour avoir la liste des homes";
}
