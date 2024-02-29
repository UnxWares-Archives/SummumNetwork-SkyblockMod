package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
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
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/misc/frame.png"), 64, 64);
    }

    @Override
    protected void initComponent() {
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, alpha);
    }
}
