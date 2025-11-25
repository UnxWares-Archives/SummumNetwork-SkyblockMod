package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.basemod.client.ui.UIComponent;
import fr.summumnetwork.basemod.client.ui.UINode;
import fr.summumnetwork.basemod.client.ui.font.FontRenderer;
import fr.summumnetwork.basemod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.AtlasTextures;
import net.minecraft.util.text.ITextComponent;

import java.awt.*;
import java.util.List;

import static fr.summumnetwork.basemod.client.ClientProxy.fontManager;

public class TooltipComponent extends UIComponent {

    private final float textScale;

    private List<ITextComponent> tooltips;
    private boolean centerText;

    public TooltipComponent(UINode parentNode, float textScale, ITextComponent... tooltips) {
        super(parentNode, 0, 0, 0, 0);
        this.textScale = textScale;
        this.tooltips = Lists.newArrayList(tooltips);
    }

    public TooltipComponent(UINode parentNode, ITextComponent... tooltips) {
        super(parentNode, 0, 0, 0, 0);
        this.textScale = 0.05f;
        this.tooltips = Lists.newArrayList(tooltips);
    }

    @Override
    protected void initComponent() {
        this.updateTooltipsBounds();
    }

    public void renderTooltip(MatrixStack matrixStack, double x, double y) {
        final int width = 520;
        final int height = 62;

        final double renderScale = 4.5;

        int repeatCenter = 0;
        if (this.tooltips.size() > 2) repeatCenter = this.tooltips.size() / 2;
        final double totalHeight = ((height * 2) + (height * repeatCenter) / renderScale);

        final double xPadding = 1;
        final double yPadding = 2;
        final double textMargin = 80;
        final double tooltipX = x - xPadding;
        final double tooltipY = y - (totalHeight /  renderScale);

        //TOP
        UIUtils.renderTexturedRect(AtlasTextures.TOOLTIPS, tooltipX - xPadding, tooltipY - yPadding, (double) width / renderScale, (double) height / renderScale, 2, 2, width, height, 1f);
        //CENTER
        for (int i = 0; i < repeatCenter; i++) {
            UIUtils.renderTexturedRect(AtlasTextures.TOOLTIPS, tooltipX - xPadding, (tooltipY - yPadding) + (((double) height / renderScale) * (i + 1)), (double) width / renderScale, (double) height / renderScale, 1044, 2, width, height, 1f);
        }
        //BOTTOM
        UIUtils.renderTexturedRect(AtlasTextures.TOOLTIPS, tooltipX - xPadding, (tooltipY - yPadding) + (((double) height / renderScale) * (repeatCenter + 1)), (double) width / renderScale, (double) height / renderScale, 523, 2, width, height, 1f);


        double yOffset = textMargin;
        for (ITextComponent text : tooltips) {
            if (this.centerText) FontRenderer.drawCenteredXString(matrixStack, fontManager, text.getString(), (tooltipX - xPadding + ((double) width / 2 / renderScale)) / textScale, (tooltipY / this.textScale) + yOffset + totalHeight, this.textScale, Color.WHITE);
            else FontRenderer.drawString(matrixStack, fontManager, text.getString(), (tooltipX + xPadding) / this.textScale + textMargin,(tooltipY / this.textScale) + yOffset, this.textScale, Color.WHITE);
            yOffset += fontManager.getTextHeight(text.getString());
        }
    }

    public void updateTooltipsBounds() {
        int width = 0;
        int totalHeight = 0;

        for (ITextComponent text : tooltips) {
            int textWidth = (int) (fontManager.getTextWidth(text.getString()) * this.textScale);
            width = Math.max(textWidth, width);
            totalHeight += (int) (fontManager.getTextHeight(text.getString()) * this.textScale);
        }

        this.width = width + 1;
        this.height = totalHeight;
    }

    public void changeTooltips(ITextComponent... tooltips) {
        this.tooltips = Lists.newArrayList(tooltips);
        this.updateTooltipsBounds();
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {}

    public List<ITextComponent> getTooltips() {
        return tooltips;
    }

    public void setCenterText(boolean centerText) {
        this.centerText = centerText;
    }
}
