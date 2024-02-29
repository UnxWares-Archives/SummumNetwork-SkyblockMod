package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.flex.HorizontalFlexComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextInputComponent;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;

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

public class AreaEditTimeComponent extends UIComponent {

    private final UITexture texture;
    private final AreaPacketData data;

    public AreaEditTimeComponent(UINode parentNode, double x, double y, UITexture texture, AreaPacketData data) {
        super(parentNode,
                x,
                y,
                343,
                144);
        this.texture = texture;
        this.data = data;
    }

    @Override
    protected void initComponent() {
        final HorizontalFlexComponent middleFlex = new HorizontalFlexComponent(this, 0, -4);
        final AreaEditToggleComponent toggleComponent = new AreaEditToggleComponent(middleFlex, 0, -15, this.texture, this.data.isOverrideTime());
        final TextInputComponent input =
                new TextInputComponent(middleFlex, 0, 0, 5, 9, 0.06f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getTime()), 5);
        toggleComponent.addToggleListener(this.data::setOverrideTime);
        input.setDefaultValue("6000");
        input.addTextChangeListener((text) -> this.data.setTime(Integer.parseInt(text)));

        middleFlex.addChildren(input, new TextComponent(middleFlex, 0, 0, "TICKS", 0.06f, ColorUtils.WHITE.getColor()));
        middleFlex.setSpaceBetween(2f);

        this.addChildren(middleFlex.centerX().centerY(), toggleComponent.centerX().endY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 350, 0, 343, 144, alpha);
    }
}
