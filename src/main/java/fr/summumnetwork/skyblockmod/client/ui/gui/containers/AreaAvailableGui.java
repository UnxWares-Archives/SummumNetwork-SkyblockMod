package fr.summumnetwork.skyblockmod.client.ui.gui.containers;

/*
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
import fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.AreaElementComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.HorizontalPageSelectorComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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

public class AreaAvailableGui extends UIContainer {

    private final UITexture texture;
    private final AreaManager areaManager;
    private final int pageSize;

    private HorizontalPageSelectorComponent pageSelectorComponent;
    private List<Area> areas;
    private int currentPage;

    public AreaAvailableGui(AreaManager areaManager) {
        super(new TranslationTextComponent("gui.skyblockmod.area.available"),
                1521,
                796);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/containers/areas/available.png"), 1521, 796);
        this.areaManager = areaManager;
        this.pageSize = 5;
    }

    @Override
    protected void initContainer() {
        this.areas = this.areaManager.getAreas().stream().sorted(Comparator.comparingInt(Area::getId))
                .filter(area -> area.getDimension().equals(
                        Objects.requireNonNull(this.areaManager.getGameplayManager().getMinecraft().player).level.dimension().location()) ||
                        area.equals(this.areaManager.getAreas().stream().min(Comparator.comparingInt(Area::getId)).orElse(null))).collect(Collectors.toList());

        this.pageSelectorComponent = new HorizontalPageSelectorComponent(this.getNode(), 0, -20);
        this.pageSelectorComponent.setCurrentPage(this.currentPage);
        this.pageSelectorComponent.setTotalPages((int) Math.ceil((double) this.areas.size() / this.pageSize));

        this.refreshAreaElements(true);

        this.addComponents(this.pageSelectorComponent.centerX().endY());
    }

    @Override
    public void tick() {
        super.tick();

        if (this.currentPage != this.pageSelectorComponent.getCurrentPage()) {
            this.currentPage = this.pageSelectorComponent.getCurrentPage();
            this.refreshAreaElements(false);
        }
    }

    private void refreshAreaElements(boolean initContainer) {
        this.components.removeAll(this.components.stream().filter(c -> c instanceof AreaElementComponent).collect(Collectors.toSet()));

        final int startIndex = this.pageSelectorComponent.getCurrentPage() * this.pageSize;
        final int endIndex = Math.min(startIndex + pageSize, this.areas.size());
        int yOffset = 150;

        for (int i = startIndex; i < endIndex; i++) {
            final Area area = this.areas.stream().skip(i).findFirst().orElse(null);
            final AreaElementComponent component = new AreaElementComponent(this.getNode(), 0, yOffset, this.areaManager,  area);
            if (!initContainer) component.refresh();

            this.addComponents(component.centerX());

            yOffset += 115;
        }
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
