package fr.summumnetwork.skyblockmod.core.utils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.awt.*;

public enum ColorUtils {

    BLACK(Color.BLACK),
    WHITE(Color.WHITE),
    LIGHT_GRAY(new Color(85, 85, 85)),
    LIGHT_GREEN(Color.GREEN),
    SPECIAL_ORANGE(new Color(184, 65, 45)),
    SPECIAL_ORANGE_1(new Color(130, 36, 21)),
    RAINBOW(Color.getHSBColor((System.currentTimeMillis() % 4000L) / 4000.0f, 0.8f, 0.8f))
    ;

    private final Color color;

    ColorUtils(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
