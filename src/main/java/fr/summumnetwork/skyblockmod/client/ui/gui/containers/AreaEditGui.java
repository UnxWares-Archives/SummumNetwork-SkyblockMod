package fr.summumnetwork.skyblockmod.client.ui.gui.containers;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.AreaDeleteComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit.*;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;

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

public class AreaEditGui extends UIContainer {

    private final UITexture texture;
    private final UITexture componentsTexture;
    private final AreaManager areaManager;
    private final Area area;

    public AreaEditGui(AreaManager areaManager, Area area) {
        super(new TranslationTextComponent("gui.skyblockmod.area.modify"),
                1521,
                796);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/containers/areas/edit.png"), 1521, 796);
        this.componentsTexture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.areaManager = areaManager;
        this.area = area;
    }

    @Override
    protected void initContainer() {
        final AreaPacketData data = new AreaPacketData(this.area);
        this.areaManager.setEditingArea(data);

        final TexturedButtonComponent cancelButton = new TexturedButtonComponent(this.getNode(), -243, -29, 150, 47, this.componentsTexture, 210, 447, 150, 47);
        final TexturedButtonComponent saveButton = new TexturedButtonComponent(this.getNode(), -32, -29, 199, 47, this.componentsTexture, 0, 447, 199, 47);

        final int horizontalPadding = 168;
        final int verticalPadding= 166;

        this.addComponents(new AreaEditTimeComponent(this.getNode(), horizontalPadding, verticalPadding, data),
                new AreaEditWeatherComponent(this.getNode(), horizontalPadding, 0, data).centerY(),
                new AreaEditPriorityComponent(this.getNode(), horizontalPadding, -verticalPadding, data).endY(),
                new AreaEditNameComponent(this.getNode(), 0, verticalPadding, data).centerX(),
                new AreaEditFlagsComponent(this.getNode(), 0, 0, this.area).centerX().centerY(),
                new AreaEditTriggersComponent(this.getNode(), 0, -verticalPadding, this.area).centerX().endY(),
                new AreaEditPositionsComponent(this.getNode(), -horizontalPadding, verticalPadding, data).endX(),
                new AreaDeleteComponent(this.getNode(), -horizontalPadding, -verticalPadding, this.area).endX().endY());

        cancelButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.onClose();
            this.areaManager.setEditingArea(null);
            this.areaManager.showAvailableMenu();
        });

        saveButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            System.out.println("[Save] ID : " + this.areaManager.getEditingArea().getId());
            System.out.println("[Save] Name : " + this.areaManager.getEditingArea().getName());
            System.out.println("[Save] Priority : " + this.areaManager.getEditingArea().getPriority());
            System.out.println("[Save] Time : " + this.areaManager.getEditingArea().getTime());
            System.out.println("[Save] TimeOverride : " + this.areaManager.getEditingArea().isOverrideTime());
            System.out.println("[Save] Weather : " + this.areaManager.getEditingArea().getWeather());
            System.out.println("[Save] Weather Override : " + this.areaManager.getEditingArea().isOverrideWeather());
            System.out.println("[Save] Dimension : " + this.areaManager.getEditingArea().getDimension());
            System.out.println("[Save] aPositions : " + this.areaManager.getEditingArea().getaPosition());
            System.out.println("[Save] bPositions : " + this.areaManager.getEditingArea().getbPosition());
            this.areaManager.applyEditedAreaChanges();
        });

        this.addComponents(cancelButton.endX().endY(), saveButton.endX().endY());
    }

    @Override
    public void onClose() {
        super.onClose();
    }

    @Override
    protected void renderContainerBackground(MatrixStack matrixStack, double x, double y, double width, double height) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height);
    }

    @Override
    public int getScaleFactor() {
        return 4;
    }
}
