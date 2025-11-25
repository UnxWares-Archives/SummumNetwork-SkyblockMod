package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.basemod.client.ui.UIComponent;
import fr.summumnetwork.basemod.client.ui.UINode;
import fr.summumnetwork.basemod.client.ui.UITexture;
import fr.summumnetwork.basemod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.SkyblockConstants;
import net.minecraft.util.ResourceLocation;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class FrameComponent extends UIComponent {

    private final UITexture texture;

    public FrameComponent(UINode parentNode, double x, double y, double width, double height) {
        super(parentNode,
                x,
                y,
                width,
                height);
        this.texture = new UITexture(new ResourceLocation(SkyblockConstants.MOD_ID, "textures/gui/components/misc/frame.png"), 64, 64);
    }

    @Override
    protected void initComponent() {
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, alpha);
    }
}
