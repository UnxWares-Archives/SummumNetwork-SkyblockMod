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
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class TexturedComponent extends UIComponent {

    private final UITexture texture;

    private float uMin, vMin, uWidth, vHeight;

    public TexturedComponent(UINode parentNode, double x, double y, double width, double height, UITexture texture) {
        super(parentNode, x, y, width, height);
        this.texture = texture;
    }

    public TexturedComponent(UINode parentNode, double x, double y, double width, double height, UITexture texture, float uMin, float vMin, float uWidth, float vHeight) {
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
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        if (uMin == 0 && vMin == 0 && uWidth == 0 && vHeight == 0) UIUtils.renderTexturedRect(this.texture, x, y, width, height, alpha);
        else UIUtils.renderTexturedRect(this.texture, x, y, width, height, this.uMin, this.vMin, this.uWidth, this.vHeight, alpha);
    }
}
