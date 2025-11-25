package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.basemod.client.ui.UIComponent;
import fr.summumnetwork.basemod.client.ui.UINode;
import fr.summumnetwork.basemod.client.ui.UITexture;
import fr.summumnetwork.basemod.client.ui.gui.components.misc.TextInputComponent;
import fr.summumnetwork.basemod.client.ui.utils.UIUtils;
import fr.summumnetwork.basemod.common.utils.ColorUtils;
import fr.summumnetwork.skyblockmod.common.network.data.AreaPacketData;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaEditNameComponent extends UIComponent {

    private final UITexture texture;
    private final AreaPacketData data;

    public AreaEditNameComponent(UINode parentNode, double x, double y, UITexture texture, AreaPacketData data) {
        super(parentNode,
                x,
                y,
                343,
                120);
        this.texture = texture;
        this.data = data;
    }

    @Override
    protected void initComponent() {
        final TextInputComponent input = new TextInputComponent(this, 0, 2.5, 50, 20, 0.06f, ColorUtils.WHITE.getColor(), this.data.getName(), 16);
        input.addTextChangeListener(this.data::setName);

        this.addChildren(input.centerX().centerY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 350, 282, 343, 120, alpha);
    }
}
