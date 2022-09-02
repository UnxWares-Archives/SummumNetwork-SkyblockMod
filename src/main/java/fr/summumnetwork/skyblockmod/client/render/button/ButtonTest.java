package fr.summumnetwork.skyblockmod.client.render.button;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.items.SummumCoinItem;
import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;

public class ButtonTest extends ModButton {
    static ResourceLocation buttonTexture = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/test_btn.png");
    static ITextComponent textComponent = new StringTextComponent("");
    static int buttonXSize = 50;
    static int buttonYSize = 50;
    static int textureXDrawPoint = 51;
    static int textureYDrawPoint;
    static int textureXDrawPointOnHover;
    static int textureYDrawPointOnHover = textureYDrawPoint;

    public ButtonTest(int XDrawPoint, int YDrawPoint) {
        super(XDrawPoint, YDrawPoint, buttonXSize, buttonYSize, textureXDrawPoint, textureYDrawPoint,
                textureXDrawPointOnHover, textureYDrawPointOnHover, buttonTexture, textComponent, (modButton) -> {
                    onClick();
        });
    }

    private static void onClick() {

    }

}
