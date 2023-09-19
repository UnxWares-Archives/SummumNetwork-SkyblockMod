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
import fr.summumnetwork.skyblockmod.client.ui.gui.components.icons.IconComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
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

public class AreaEditWeatherComponent extends UIComponent {

    private final UITexture texture;
    private final Area area;

    public AreaEditWeatherComponent(UINode parentNode, double x, double y, Area area) {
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
        final HorizontalFlexComponent middleFlex = new HorizontalFlexComponent(this, 0, 0);

        middleFlex.addChildren(new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_SUN),
                new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_RAIN),
                new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_THUNDER));
        middleFlex.setSpaceBetween(10f);

        this.addChildren(middleFlex.centerX().centerY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 0, 297, 343, 144);
    }
}
