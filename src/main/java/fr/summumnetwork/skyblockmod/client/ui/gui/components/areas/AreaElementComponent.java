package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TooltipComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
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

public class AreaElementComponent extends UIComponent {

    private final UITexture texture;
    private final AreaManager areaManager;
    private final Area area;

    public AreaElementComponent(UINode parentNode, double x, double y, AreaManager areaManager, Area area) {
        super(parentNode,
                x,
                y,
                1002,
                83);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/element.png"), 1002, 125);
        this.areaManager = areaManager;
        this.area = area;
    }

    @Override
    protected void initComponent() {
        final TexturedButtonComponent modifyButton = new TexturedButtonComponent(this, -106, 0, 167, 38, this.texture, 0, 87, 167, 38);
        final TexturedButtonComponent highlightButton = new TexturedButtonComponent(this, -41, 0, 38, 38, this.texture, 191, 87, 38, 38);
        final TooltipComponent highlightTooltip = new TooltipComponent(this, 0.05f, this.getHighlightTooltips());

        modifyButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.areaManager.showEditMenu(this.area);
        });

        highlightButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.area.setHighlighted(!this.area.isHighlighted());

            System.out.println("Is highlighted: " + this.area.isHighlighted());
            highlightTooltip.changeTooltips(this.getHighlightTooltips());
        });
        highlightButton.addChildren(highlightTooltip);

        this.addChildren(
                new TextComponent(this, 25, 0, String.format("%s (id: %s)", this.area.getName(), this.area.getId()), 0.07f, ColorUtils.LIGHT_GRAY.getColor()).centerY(),
                highlightButton.centerY().endX(), modifyButton.centerY().endX());
    }

    public void refresh() {
        this.init();
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 0, 0, 1002, 83);
    }

    private ITextComponent[] getHighlightTooltips() {
        return new TranslationTextComponent[]{
                new TranslationTextComponent("component.skyblockmod.area.element.tooltip.highlight"),
                this.area.isHighlighted() ? new TranslationTextComponent("misc.skyblockmod.status.show") :
                        new TranslationTextComponent("misc.skyblockmod.status.hide")
        };
    }
}
