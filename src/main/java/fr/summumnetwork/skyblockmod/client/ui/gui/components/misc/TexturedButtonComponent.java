package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;

public class TexturedButtonComponent extends UIComponent {

    private final UITexture texture;
    private final float uMin, vMin, uWidth, vHeight;

    public TexturedButtonComponent(UINode parentNode, double x, double y, double width, double height, UITexture texture, float uMin, float vMin, float uWidth, float vHeight) {
        super(parentNode, x, y, width, height);
        this.texture = texture;
        this.uMin = uMin;
        this.vMin = vMin;
        this.uWidth = uWidth;
        this.vHeight = vHeight;
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, this.uMin, this.vMin, this.uWidth, this.vHeight);

    }
}
