package fr.summumnetwork.skyblockmod.client.render.button;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;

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
