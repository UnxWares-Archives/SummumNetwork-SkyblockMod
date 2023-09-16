package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;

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

public class TextComponent extends UIComponent {

    private final FontManager fontManager;
    private final Color color;
    private final boolean centerText;

    private float scale;
    private String text;

    public TextComponent(UINode parentNode, int x, int y, String text, float scale, Color color) {
        super(parentNode,
                x,
                y,
                SkyblockMod.getClientManager().getFontManager().getTextWidth(text) * scale,
                SkyblockMod.getClientManager().getFontManager().getTextHeight(text) * scale,
                1);
        this.fontManager = SkyblockMod.getClientManager().getFontManager();
        this.scale = scale;
        this.color = color;
        this.centerText = false;
        this.text = text;
    }

    public TextComponent(UINode parentNode, double x, double y, String text, float scale, Color color, boolean centerText) {
        super(parentNode,
                x,
                y,
                SkyblockMod.getClientManager().getFontManager().getTextWidth(text) * scale,
                SkyblockMod.getClientManager().getFontManager().getTextHeight(text) * scale,
                1);
        this.fontManager = SkyblockMod.getClientManager().getFontManager();
        this.scale = scale;
        this.color = color;
        this.centerText = centerText;
        this.text = text;
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        FontRenderer.drawString(matrixStack, this.fontManager, this.text, x / this.scale, y / this.scale, this.scale, this.color);
    }

    private void updateBounds() {
        this.width = this.fontManager.getTextWidth(this.text) * this.scale;
        this.height = this.fontManager.getTextHeight(this.text) * this.scale;

        this.centerX();
        this.centerY();
    }

    public TextComponent setScale(float scale) {
        this.scale = scale;
        return this;
    }

    public void setText(String text) {
        this.text = text;
        if (this.centerText) this.updateBounds();
    }
}
