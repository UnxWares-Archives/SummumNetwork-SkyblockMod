package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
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

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class TextComponent extends UIComponent {

    private final FontManager fontManager;
    private final Color color;

    private float scale;
    private String text;
    private boolean isShadowed;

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
        this.text = text;
    }

    public TextComponent(UINode parentNode, double x, double y, String text, float scale, Color color) {
        super(parentNode,
                x,
                y,
                SkyblockMod.getClientManager().getFontManager().getTextWidth(text) * scale,
                SkyblockMod.getClientManager().getFontManager().getTextHeight(text) * scale,
                1);
        this.fontManager = SkyblockMod.getClientManager().getFontManager();
        this.scale = scale;
        this.color = color;
        this.text = text;
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        final Color color = new Color(this.color.getRed() / 255.0F, this.color.getGreen() / 255.0F, this.color.getBlue() / 255.0F, alpha);

        if (this.isShadowed) FontRenderer.drawShadowedString(matrixStack, this.fontManager, this.text, x / this.scale, y / this.scale, this.scale, color);
        else FontRenderer.drawString(matrixStack, this.fontManager, this.text, x / this.scale, y / this.scale, this.scale, color);
    }

    private void updateBounds() {
        this.width = this.fontManager.getTextWidth(this.text) * this.scale;
        this.height = this.fontManager.getTextHeight(this.text) * this.scale;
    }

    public void setShadowed(boolean shadowed) {
        isShadowed = shadowed;
    }

    public TextComponent setScale(float scale) {
        this.scale = scale;
        return this;
    }

    public void setText(String text) {
        this.text = text;
    }
}
