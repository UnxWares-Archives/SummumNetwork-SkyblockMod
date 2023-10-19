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
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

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
    private final AreaPacketData data;

    public AreaEditPositionsComponent(UINode parentNode, double x, double y, AreaPacketData data) {
        super(parentNode,
                x,
                y,
                343,
                288);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.data = data;
    }

    @Override
    protected void initComponent() {
        final HorizontalFlexComponent aPositionFlex = new HorizontalFlexComponent(this, 0, 69);
        final HorizontalFlexComponent bPositionFlex = new HorizontalFlexComponent(this, 0, -48);

        /* A Position Component */
        final TextInputComponent aPosXInput =
                new TextInputComponent(aPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getaPosition().x()), 13);
        aPosXInput.setDefaultValue("0");
        aPosXInput.addTextChangeListener((text) -> this.data.setaPosition(new Vector3d(Double.parseDouble(text), this.data.getaPosition().y(), this.data.getaPosition().z())));
        final TextInputComponent aPosYInput =
                new TextInputComponent(aPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getaPosition().y()), 13);
        aPosYInput.setDefaultValue("0");
        aPosYInput.addTextChangeListener((text) -> this.data.setaPosition(new Vector3d(this.data.getaPosition().x(), Double.parseDouble(text), this.data.getaPosition().z())));
        final TextInputComponent aPosZInput =
                new TextInputComponent(aPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getaPosition().z()), 13);
        aPosZInput.setDefaultValue("0");
        aPosZInput.addTextChangeListener((text) -> this.data.setaPosition(new Vector3d(this.data.getaPosition().x(), this.data.getaPosition().y(), Double.parseDouble(text))));

        aPositionFlex.addChildren(aPosXInput, aPosYInput, aPosZInput);
        aPositionFlex.setSpaceBetween(5f);

        /* B Position Component */
        final TextInputComponent bPosXInput =
                new TextInputComponent(bPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getbPosition().x()), 13);
        bPosXInput.setDefaultValue("0");
        bPosXInput.addTextChangeListener((text) -> this.data.setbPosition(new Vector3d(Double.parseDouble(text), this.data.getbPosition().y(), this.data.getbPosition().z())));
        final TextInputComponent bPosYInput =
                new TextInputComponent(bPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getbPosition().y()), 13);
        bPosYInput.setDefaultValue("0");
        bPosYInput.addTextChangeListener((text) -> this.data.setbPosition(new Vector3d(this.data.getbPosition().x(), Double.parseDouble(text), this.data.getbPosition().z())));
        final TextInputComponent bPosZInput =
                new TextInputComponent(bPositionFlex, 0, 0, 5, 9, 0.05f, ColorUtils.WHITE.getColor(), String.valueOf(this.data.getbPosition().z()), 13);
        bPosZInput.setDefaultValue("0");
        bPosZInput.addTextChangeListener((text) -> this.data.setbPosition(new Vector3d(this.data.getbPosition().x(), this.data.getbPosition().y(), Double.parseDouble(text))));

        bPositionFlex.addChildren(bPosXInput, bPosYInput, bPosZInput);
        bPositionFlex.setSpaceBetween(5f);

        this.addChildren(aPositionFlex.centerX(), bPositionFlex.centerX().endY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 0, 0, 343, 288);
    }
}
