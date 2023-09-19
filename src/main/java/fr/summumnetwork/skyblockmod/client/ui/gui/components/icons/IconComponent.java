package fr.summumnetwork.skyblockmod.client.ui.gui.components.icons;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.util.ResourceLocation;

import java.awt.*;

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

public class IconComponent extends UIComponent {

    private final UITexture texture;
    private final Icons icon;

    private Color color;
    private float alpha;

    public IconComponent(UINode parentNode, double x, double y, double width, double height, Icons icon) {
        super(parentNode, x, y, width, height);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/icons/icons_atlas.png"), 256, 128);
        this.icon = icon;
        this.color = ColorUtils.WHITE.getColor();
        this.alpha = 1.0f;
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        RenderSystem.color4f(this.color.getRed() / 255f, this.color.getGreen() / 255f, this.color.getBlue() / 255f, this.alpha);
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, this.icon.getuMin(), this.icon.getvMin(), this.icon.getuWidth(), this.icon.getvHeight());
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public IconComponent withColor(Color color) {
        this.color = color;
        return this;
    }

    public IconComponent withColor(Color color, float alpha) {
        this.color = color;
        this.alpha = alpha;
        return this;
    }

    public enum Icons {
        ARROW_RIGHT(0,0, 64, 64),
        ARROW_UP(64, 0, 64, 64),
        ARROW_LEFT(0, 64, 64, 64),
        ARROW_DOWN(64, 64, 64, 64),
        WEATHER_SUN(128, 0, 64, 64),
        WEATHER_RAIN(128, 64, 64, 64),
        WEATHER_THUNDER(192, 0, 64, 64);

        private final int uMin;
        private final int vMin;
        private final int uWidth;
        private final int vHeight;

        Icons(int uMin, int vMin, int uWidth, int vHeight) {
            this.uMin = uMin;
            this.vMin = vMin;
            this.uWidth = uWidth;
            this.vHeight = vHeight;
        }

        public int getuMin() {
            return uMin;
        }

        public int getvMin() {
            return vMin;
        }

        public int getuWidth() {
            return uWidth;
        }

        public int getvHeight() {
            return vHeight;
        }
    }
}
