package fr.summumnetwork.skyblockmod.core.utils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.awt.*;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum ColorUtils {

    BLACK(Color.BLACK),
    WHITE(Color.WHITE),
    LIGHT_GRAY(new Color(85, 85, 85)),
    LIGHT_GREEN(Color.GREEN),
    SPECIAL_ORANGE(new Color(184, 65, 45)), //SUMMUMNETWORK COLOR
    SPECIAL_ORANGE_1(new Color(130, 36, 21)), //SUMMUMNETWORK COLOR VARIANT
    PORCELAIN_PINK(new Color(220, 199, 199)),
    YELLOW(Color.YELLOW),
    LIGHT_BLUE(new Color(39, 180, 198)),
    DARK_BLUE(new Color(17, 17, 202)),
    ;

    private final Color color;

    ColorUtils(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public static Color getRainbowColor() {
        return Color.getHSBColor((System.currentTimeMillis() % 4000L) / 4000.0f, 0.8f, 0.8f);
    }
}
