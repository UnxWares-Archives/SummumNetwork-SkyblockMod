package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class TexturedButtonComponent extends UIComponent {

    private final UITexture texture;
    private final float uMin, vMin, uWidth, vHeight;

    private float customAlpha;

    public TexturedButtonComponent(UINode parentNode, double x, double y, double width, double height, UITexture texture, float uMin, float vMin, float uWidth, float vHeight) {
        super(parentNode, x, y, width, height);
        this.texture = texture;
        this.uMin = uMin;
        this.vMin = vMin;
        this.uWidth = uWidth;
        this.vHeight = vHeight;
        this.customAlpha = 1f;
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, this.customAlpha);

        UIUtils.renderTexturedRect(this.texture, x, y, width, height, this.uMin, this.vMin, this.uWidth, this.vHeight);

        RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public void setCustomAlpha(float customAlpha) {
        this.customAlpha = customAlpha;
    }
}
