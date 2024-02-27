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
import fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit.flag.AreaEditFlagsStatusComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.HorizontalPageSelectorComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.stream.Collectors;

public class AreaEditFlagGui extends UIContainer {

    private final UITexture texture;
    private final UITexture componentsTexture;
    private final AreaManager areaManager;
    private final AreaPacketData data;
    private final int pageSize;

    private HorizontalPageSelectorComponent pageSelectorComponent;
    private int currentPage;

    public AreaEditFlagGui(AreaManager areaManager, AreaPacketData data) {
        super(new TranslationTextComponent("gui.skyblockmod.area.modify.flag"),
                1521,
                796);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/containers/areas/edit.png"), 1521, 796);
        this.componentsTexture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 591);
        this.areaManager = areaManager;
        this.data = data;
        this.pageSize = 12;
    }

    @Override
    protected void initContainer() {
        final TexturedButtonComponent cancelButton = new TexturedButtonComponent(this.getNode(), -243, -29, 150, 47, this.componentsTexture, 210, 447, 150, 47);
        final TexturedButtonComponent saveButton = new TexturedButtonComponent(this.getNode(), -32, -29, 199, 47, this.componentsTexture, 0, 447, 199, 47);

        this.pageSelectorComponent = new HorizontalPageSelectorComponent(this.getNode(), 0, -20);
        this.pageSelectorComponent.setCurrentPage(this.currentPage);
        this.pageSelectorComponent.setTotalPages((int) Math.ceil((double) this.data.getFlags().size() / this.pageSize));

        cancelButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.closeScreen();
            this.areaManager.setEditingArea(null);
            this.areaManager.showAvailableMenu();
        });
        saveButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.areaManager.applyEditedAreaChanges();
        });

        this.refreshElements(true);

        this.addComponents(this.pageSelectorComponent.centerX().endY(), cancelButton.endX().endY(), saveButton.endX().endY());
    }

    @Override
    public void tick() {
        super.tick();

        if (this.currentPage != this.pageSelectorComponent.getCurrentPage()) {
            this.currentPage = this.pageSelectorComponent.getCurrentPage();
            this.refreshElements(false);
        }
    }

    private void refreshElements(boolean initContainer) {
        this.components.removeAll(this.components.stream().filter(c -> c instanceof AreaEditFlagsStatusComponent).collect(Collectors.toSet()));

        final int startIndex = this.pageSelectorComponent.getCurrentPage() * this.pageSize;
        final int endIndex = Math.min(startIndex + pageSize, this.data.getFlags().size());
        int xOffset = 50;
        int yOffset = 151;

        for (int i = startIndex; i < endIndex; i++) {
            final AreaEditFlagsStatusComponent flagComponent = new AreaEditFlagsStatusComponent(this.getNode(), xOffset, yOffset, this.componentsTexture, this.data.getFlags(), i);
            if (!initContainer) flagComponent.refresh();


            this.addComponents(flagComponent);

            xOffset += 363;
            if (xOffset > 1139) {
                xOffset = 50;
                yOffset += 170;
            }
        }
    }

    @Override
    protected void renderContainerBackground(MatrixStack matrixStack, double x, double y, double width, double height) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height);
    }

    @Override
    public double getScaleFactor() {
        return 3.5;
    }
}
