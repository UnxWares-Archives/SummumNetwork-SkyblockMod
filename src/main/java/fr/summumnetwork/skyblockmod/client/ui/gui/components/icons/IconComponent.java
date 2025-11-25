package fr.summumnetwork.skyblockmod.client.ui.gui.components.icons;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.basemod.client.ui.UIComponent;
import fr.summumnetwork.basemod.client.ui.UINode;
import fr.summumnetwork.basemod.client.ui.UITexture;
import fr.summumnetwork.basemod.client.ui.utils.UIUtils;
import fr.summumnetwork.basemod.common.utils.ColorUtils;
import fr.summumnetwork.skyblockmod.SkyblockConstants;
import net.minecraft.util.ResourceLocation;

import java.awt.*;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class IconComponent extends UIComponent {

    private final UITexture texture;
    private final Icons icon;

    private Color color;

    public IconComponent(UINode parentNode, double x, double y, double width, double height, Icons icon) {
        super(parentNode, x, y, width, height);
        this.texture = new UITexture(new ResourceLocation(SkyblockConstants.MOD_ID, "textures/gui/components/icons/icons_atlas.png"), 256, 128);
        this.icon = icon;
        this.color = ColorUtils.WHITE.getColor();
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        RenderSystem.color4f(this.color.getRed() / 255f, this.color.getGreen() / 255f, this.color.getBlue() / 255f, alpha);
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, this.icon.getuMin(), this.icon.getvMin(), this.icon.getuWidth(), this.icon.getvHeight(), alpha);
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public IconComponent withColor(Color color) {
        this.color = color;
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
