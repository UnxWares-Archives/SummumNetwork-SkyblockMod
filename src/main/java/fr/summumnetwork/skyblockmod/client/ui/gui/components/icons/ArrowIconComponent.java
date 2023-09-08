package fr.summumnetwork.skyblockmod.client.ui.gui.components.icons;/*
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
import net.minecraft.util.ResourceLocation;

public class ArrowIconComponent extends UIComponent {

    private final UITexture texture;
    private final Direction direction;

    public ArrowIconComponent(UINode parentNode, double x, double y, double width, double height, Direction direction) {
        super(parentNode,
                x,
                y,
                width,
                height);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/misc/icons/light_grey_arrows.png"), 128, 128);
        this.direction = direction;
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, this.direction.getuMin(), this.direction.getvMin(), this.direction.getuWidth(), this.direction.getvHeight());
    }

    public enum Direction {
        RIGHT(0,0, 64, 64),
        UP(64, 0, 64, 64),
        LEFT(0, 64, 64, 64),
        DOWN(64, 64, 64, 64);

        private final float uMin, vMin;
        private final float uWidth, vHeight;

        Direction(float uMin, float vMin, float uWidth, float vHeight) {
            this.uMin = uMin;
            this.vMin = vMin;
            this.uWidth = uWidth;
            this.vHeight = vHeight;
        }

        public float getuMin() {
            return uMin;
        }

        public float getuWidth() {
            return uWidth;
        }

        public float getvMin() {
            return vMin;
        }

        public float getvHeight() {
            return vHeight;
        }
    }
}
