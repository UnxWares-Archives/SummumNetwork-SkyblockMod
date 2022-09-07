package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.util.text.TextFormatting;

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

}
