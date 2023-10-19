package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.flex.HorizontalFlexComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextInputComponent;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.util.ResourceLocation;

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

public class AreaEditPriorityComponent extends UIComponent {

    private final UITexture texture;
    private final AreaPacketData data;

    public AreaEditPriorityComponent(UINode parentNode, double x, double y, AreaPacketData data) {
        super(parentNode,
                x,
                y,
                343,
                120);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.data = data;
    }

    @Override
    protected void initComponent() {
        final HorizontalFlexComponent middleFlex = new HorizontalFlexComponent(this, 0, 9.25);
        final TextComponent minus = new TextComponent(middleFlex, 0, 0, "-", 0.06f, ColorUtils.WHITE.getColor());
        final TextComponent plus = new TextComponent(middleFlex, 0, 0, "+", 0.06f, ColorUtils.WHITE.getColor());
        final TextInputComponent input =
                new TextInputComponent(middleFlex, 0, 0, 5, 9, 0.06f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getPriority()), 4);
        minus.addMouseClickListeners((mouseX, mouseY, id) -> {
            int value = Integer.parseInt(input.getValue());
            if (value <= 0) return;

            input.setValue(String.valueOf(value - 1));
        });
        plus.addMouseClickListeners((mouseX, mouseY, id) -> {
            int value = Integer.parseInt(input.getValue());
            input.setValue(String.valueOf(value + 1));
        });
        input.addTextChangeListener((text) -> {
            System.out.println(text);
            this.data.setPriority(Integer.parseInt(text));
        });

        middleFlex.addChildren(minus, input, plus);
        middleFlex.setSpaceBetween(3f);

        this.addChildren(middleFlex.centerX().centerY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 350, 153, 343, 120);
    }
}
