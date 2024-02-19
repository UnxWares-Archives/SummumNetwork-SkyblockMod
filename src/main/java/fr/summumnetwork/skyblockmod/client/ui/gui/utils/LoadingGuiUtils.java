package fr.summumnetwork.skyblockmod.client.ui.gui.utils;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

public class LoadingGuiUtils {

    private static final FontManager FONT = SkyblockMod.getClientManager().getFontManager();

    public static void renderLoadingGui(MatrixStack matrixStack, UITexture background, ITextComponent text) {
        final Minecraft mc = Minecraft.getInstance();
        final int scaledWidth = mc.getMainWindow().getScaledWidth();
        final int scaledHeight = mc.getMainWindow().getScaledHeight();
        final int bandHeight = scaledHeight / 5;

        UIUtils.renderTexturedRect(background, 0, 0, scaledWidth, scaledHeight);
        UIUtils.renderColoredRect(0, scaledHeight - bandHeight, scaledWidth, bandHeight, Color.BLACK, 0.4f);

        final String textString = text.getString();
        final float textScale = 0.08f;
        FontRenderer.drawCenteredXString(matrixStack, FONT, textString,
                ((double) scaledWidth / 2) / textScale, (scaledHeight - ((double) bandHeight / 2) - (FONT.getTextHeight(textString) * textScale)) / textScale,
                textScale, Color.WHITE);
    }
}
