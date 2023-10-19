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
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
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

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaEditWeatherComponent extends UIComponent {

    private final UITexture texture;
    private final AreaPacketData data;

    public AreaEditWeatherComponent(UINode parentNode, double x, double y, AreaPacketData data) {
        super(parentNode,
                x,
                y,
                343,
                144);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.data = data;
    }

    @Override
    protected void initComponent() {
        final HorizontalFlexComponent middleFlex = new HorizontalFlexComponent(this, 0, 0);
        final AreaEditToggleComponent toggleComponent = new AreaEditToggleComponent(middleFlex, 0, -15, this.data.isOverrideWeather());
        final IconComponent clearIcon = new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_SUN);
        final IconComponent rainIcon = new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_RAIN);
        final IconComponent thunderIcon = new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_THUNDER);
        toggleComponent.addToggleListener(this.data::setOverrideWeather);

        switch (this.data.getWeather()) {
            case CLEAR:
                clearIcon.withColor(ColorUtils.YELLOW.getColor());
                rainIcon.withColor(ColorUtils.WHITE.getColor());
                thunderIcon.withColor(ColorUtils.WHITE.getColor());
                break;
            case RAIN:
                clearIcon.withColor(ColorUtils.WHITE.getColor());
                rainIcon.withColor(ColorUtils.LIGHT_BLUE.getColor());
                thunderIcon.withColor(ColorUtils.WHITE.getColor());
                break;
            case THUNDER:
                clearIcon.withColor(ColorUtils.WHITE.getColor());
                rainIcon.withColor(ColorUtils.WHITE.getColor());
                thunderIcon.withColor(ColorUtils.DARK_BLUE.getColor());
                break;
        }

        clearIcon.addMouseClickListeners((mouseX, mouseY, id) -> {
            clearIcon.withColor(ColorUtils.YELLOW.getColor());
            rainIcon.withColor(ColorUtils.WHITE.getColor());
            thunderIcon.withColor(ColorUtils.WHITE.getColor());
            this.data.setWeather(WeatherType.CLEAR);
        });
        rainIcon.addMouseClickListeners((mouseX, mouseY, id) -> {
            clearIcon.withColor(ColorUtils.WHITE.getColor());
            rainIcon.withColor(ColorUtils.LIGHT_BLUE.getColor());
            thunderIcon.withColor(ColorUtils.WHITE.getColor());
            this.data.setWeather(WeatherType.RAIN);
        });
        thunderIcon.addMouseClickListeners((mouseX, mouseY, id) -> {
            clearIcon.withColor(ColorUtils.WHITE.getColor());
            rainIcon.withColor(ColorUtils.WHITE.getColor());
            thunderIcon.withColor(ColorUtils.DARK_BLUE.getColor());
            this.data.setWeather(WeatherType.THUNDER);
        });

        middleFlex.addChildren(clearIcon, rainIcon, thunderIcon);
        middleFlex.setSpaceBetween(10f);

        this.addChildren(middleFlex.centerX().centerY(), toggleComponent.centerX().endY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 0, 297, 343, 144);
    }
}
