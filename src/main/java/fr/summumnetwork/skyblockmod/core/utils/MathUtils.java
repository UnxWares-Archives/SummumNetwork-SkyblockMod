package fr.summumnetwork.skyblockmod.core.utils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;

public class MathUtils {

    public static int even(int number) {
        SkyblockMod.LOGGER.info(number);
        if (number % 2 != 0) {
            SkyblockMod.LOGGER.info("ODD");
            return number + 1;
        }
        SkyblockMod.LOGGER.info("EVEN");
        return number;
    }
}
