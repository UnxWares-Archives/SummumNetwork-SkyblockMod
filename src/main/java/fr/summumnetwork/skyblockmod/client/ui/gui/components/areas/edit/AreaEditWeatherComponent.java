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
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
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
    private final Area area;

    private IconComponent clearIcon;
    private IconComponent rainIcon;
    private IconComponent thunderIcon;
    private WeatherType selectedWeather;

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
        final AreaEditToggleComponent toggleComponent = new AreaEditToggleComponent(middleFlex, 0, -15, this.area.isOverrideWeather());

        this.clearIcon = new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_SUN);
        this.rainIcon = new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_RAIN);
        this.thunderIcon = new IconComponent(middleFlex, 0, 0, 24, 24, IconComponent.Icons.WEATHER_THUNDER);
        this.selectedWeather = this.area.getWeather();

        switch (this.selectedWeather) {
            case CLEAR:
                this.clearIcon.withColor(ColorUtils.YELLOW.getColor());
                this.rainIcon.withColor(ColorUtils.WHITE.getColor());
                this.thunderIcon.withColor(ColorUtils.WHITE.getColor());
                break;
            case RAINY:
                this.clearIcon.withColor(ColorUtils.WHITE.getColor());
                this.rainIcon.withColor(ColorUtils.LIGHT_BLUE.getColor());
                this.thunderIcon.withColor(ColorUtils.WHITE.getColor());
                break;
            case THUNDERING:
                this.clearIcon.withColor(ColorUtils.WHITE.getColor());
                this.rainIcon.withColor(ColorUtils.WHITE.getColor());
                this.thunderIcon.withColor(ColorUtils.DARK_BLUE.getColor());
                break;
        }

        this.clearIcon.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.selectedWeather = WeatherType.CLEAR;
            this.clearIcon.withColor(ColorUtils.YELLOW.getColor());
            this.rainIcon.withColor(ColorUtils.WHITE.getColor());
            this.thunderIcon.withColor(ColorUtils.WHITE.getColor());
        });
        this.rainIcon.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.selectedWeather = WeatherType.RAINY;
            this.clearIcon.withColor(ColorUtils.WHITE.getColor());
            this.rainIcon.withColor(ColorUtils.LIGHT_BLUE.getColor());
            this.thunderIcon.withColor(ColorUtils.WHITE.getColor());
        });
        this.thunderIcon.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.selectedWeather = WeatherType.THUNDERING;
            this.clearIcon.withColor(ColorUtils.WHITE.getColor());
            this.rainIcon.withColor(ColorUtils.WHITE.getColor());
            this.thunderIcon.withColor(ColorUtils.DARK_BLUE.getColor());
        });

        middleFlex.addChildren(clearIcon, rainIcon, thunderIcon);
        middleFlex.setSpaceBetween(10f);

        this.addChildren(middleFlex.centerX().centerY(), toggleComponent.centerX().endY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        SkyblockMod.LOGGER.info("" + this.selectedWeather);
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 0, 297, 343, 144);
    }
}
