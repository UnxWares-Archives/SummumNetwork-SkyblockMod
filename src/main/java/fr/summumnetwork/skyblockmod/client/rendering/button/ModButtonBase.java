package fr.summumnetwork.skyblockmod.client.rendering.button;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;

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

public class ModButtonBase extends ModButton {
    static ResourceLocation buttonTexture;
    static ITextComponent textComponent;
    static int buttonXSize;
    static int buttonYSize;
    static int textureXDrawPoint;
    static int textureYDrawPoint;
    static int textureXDrawPointOnHover = textureXDrawPoint;
    static int textureYDrawPointOnHover = textureYDrawPoint;

    public ModButtonBase(int XDrawPoint, int YDrawPoint) {
        super(XDrawPoint, YDrawPoint, buttonXSize, buttonYSize, textureXDrawPoint, textureYDrawPoint,
                textureXDrawPointOnHover, textureYDrawPointOnHover, buttonTexture, textComponent, (modButton) -> {
                    onClick();
        });
    }

    private static void onClick() {
    }

}
