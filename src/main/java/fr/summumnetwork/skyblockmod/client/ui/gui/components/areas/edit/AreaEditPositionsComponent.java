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
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextInputComponent;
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

public class AreaEditPositionsComponent extends UIComponent {

    private final UITexture texture;
    private final Area area;

    public AreaEditPositionsComponent(UINode parentNode, double x, double y, Area area) {
        super(parentNode,
                x,
                y,
                343,
                288);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.area = area;
    }

    @Override
    protected void initComponent() {
        final HorizontalFlexComponent aPositionFlex = new HorizontalFlexComponent(this, 0, 69);
        final HorizontalFlexComponent bPositionFlex = new HorizontalFlexComponent(this, 0, -48);

        /* A Position Component */
        final TextInputComponent aPosXInput =
                new TextInputComponent(aPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getaPosition().x()), 13);
        aPosXInput.setDefaultValue("0");
        final TextInputComponent aPosYInput =
                new TextInputComponent(aPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getaPosition().y()), 13);
        aPosYInput.setDefaultValue("0");
        final TextInputComponent aPosZInput =
                new TextInputComponent(aPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getaPosition().z()), 13);
        aPosZInput.setDefaultValue("0");

        aPositionFlex.addChildren(aPosXInput, aPosYInput, aPosZInput);
        aPositionFlex.setSpaceBetween(5f);

        /* B Position Component */
        final TextInputComponent bPosXInput =
                new TextInputComponent(bPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getbPosition().x()), 13);
        bPosXInput.setDefaultValue("0");
        final TextInputComponent bPosYInput =
                new TextInputComponent(bPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getbPosition().y()), 13);
        bPosYInput.setDefaultValue("0");
        final TextInputComponent bPosZInput =
                new TextInputComponent(bPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.area.getbPosition().z()), 13);
        bPosZInput.setDefaultValue("0");

        bPositionFlex.addChildren(bPosXInput, bPosYInput, bPosZInput);
        bPositionFlex.setSpaceBetween(5f);

        this.addChildren(aPositionFlex.centerX(), bPositionFlex.centerX().endY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 0, 0, 343, 288);
    }
}
