package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.util.text.ITextComponent;

import java.awt.*;
import java.util.List;

public class TooltipComponent extends UIComponent {

    private List<ITextComponent> tooltips;
    private float scale = 0.1f;

    public TooltipComponent(UINode parentNode, ITextComponent... tooltips) {
        super(parentNode, 0, 0, 0, 0);
        this.tooltips = Lists.newArrayList(tooltips);
    }

    public TooltipComponent(UINode parentNode, float scale, ITextComponent... tooltips) {
        super(parentNode, 0, 0, 0, 0);
        this.tooltips = Lists.newArrayList(tooltips);
        this.scale = scale;
    }

    @Override
    protected void initComponent() {
        this.updateTooltipsBounds();
    }

    public void renderTooltip(MatrixStack matrixStack, double x, double y) {
        final double xPadding = 1;
        final double yPadding = 2;
        final double tooltipX = x - xPadding;
        final double tooltipY = y - this.height - yPadding;

        UIUtils.renderColoredRect(tooltipX - 1, tooltipY - 1, this.width + 2 + xPadding, this.height + 2 + yPadding, ColorUtils.SPECIAL_ORANGE_1.getColor(), 0.85f);
        UIUtils.renderColoredRect(tooltipX, tooltipY, this.width + xPadding, this.height + yPadding, ColorUtils.SPECIAL_ORANGE.getColor(), 0.65f);

        double yOffset = 0;

        for (ITextComponent text : tooltips) {
            FontRenderer.drawString(matrixStack, fontManager, text.getString(), (tooltipX + xPadding) / scale,(tooltipY / scale) + yOffset, scale, Color.WHITE);
            yOffset += fontManager.getTextHeight(text.getString());
        }
    }

    public void updateTooltipsBounds() {
        int width = 0;
        int totalHeight = 0;

        for (ITextComponent text : tooltips) {
            int textWidth = (int) (fontManager.getTextWidth(text.getString()) * scale);
            width = Math.max(textWidth, width);
            totalHeight += (int) (fontManager.getTextHeight(text.getString()) * scale);
        }

        this.width = width + 1;
        this.height = totalHeight;
    }

    public void changeTooltips(ITextComponent... tooltips) {
        this.tooltips = Lists.newArrayList(tooltips);
        this.updateTooltipsBounds();
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {}
}
