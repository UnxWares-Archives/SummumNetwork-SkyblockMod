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
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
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

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaEditTimeComponent extends UIComponent {

    private final UITexture texture;
    private final Area area;

    public AreaEditTimeComponent(UINode parentNode, double x, double y, Area area) {
        super(parentNode,
                x,
                y,
                343,
                144);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.area = area;
    }

    @Override
    protected void initComponent() {
        final HorizontalFlexComponent middleFlex = new HorizontalFlexComponent(this, 0, -4);
        final HorizontalFlexComponent bottomFlex = new HorizontalFlexComponent(this, 0, -15);
        final TextInputComponent input =
                new TextInputComponent(middleFlex, 0, 0, 5, 9, 0.06f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getTime()), 5);
        input.setDefaultValue("6000");

        middleFlex.addChildren(input, new TextComponent(middleFlex, 0, 0, "TICKS", 0.06f, ColorUtils.WHITE.getColor()));
        middleFlex.setSpaceBetween(2f);

        bottomFlex.addChildren(new TexturedButtonComponent(bottomFlex, 0, 0, 101, 22, this.texture, 708, 385, 101, 22),
                new TexturedButtonComponent(bottomFlex, 0, 0, 101, 22, this.texture, 823, 385, 101, 22));
        bottomFlex.setSpaceBetween(3f);

        this.addChildren(middleFlex.centerX().centerY(), bottomFlex.centerX().endY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 350, 0, 343, 144);
    }
}
