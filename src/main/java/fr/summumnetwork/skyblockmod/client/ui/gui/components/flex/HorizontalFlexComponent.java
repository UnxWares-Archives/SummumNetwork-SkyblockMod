package fr.summumnetwork.skyblockmod.client.ui.gui.components.flex;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;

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

public class HorizontalFlexComponent extends UIComponent {

    private double spaceBetween;

    public HorizontalFlexComponent(UINode parentNode, double x, double y) {
        super(parentNode, x, y, 0, 0);
    }

    @Override
    protected void initComponent() {
        this.updateBounds();
    }

    @Override
    public void tick() {
        super.tick();
        this.updateBounds();
    }

    private void updateBounds() {
        int width = 0;
        int height = 0;
        int xOffset = 0;

        for (UIComponent child : this.children) {
            width += (int) child.getWidth();
            height = Math.max(height, (int) child.getHeight());

            child.setRenderX(xOffset);

            xOffset += (int) ((int) child.getWidth() + this.spaceBetween);
        }

        this.width = width + ((this.children.size() - 1) * this.spaceBetween);
        this.height = height;
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        //UIUtils.renderColoredRect(x, y, width, height, ColorUtils.SPECIAL_ORANGE.getColor());
    }

    public void setSpaceBetween(double spaceBetween) {
        this.spaceBetween = spaceBetween;
    }
}
