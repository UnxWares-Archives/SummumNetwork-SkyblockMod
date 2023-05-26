package fr.summumnetwork.skyblockmod.client.rendering.button;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.client.rendering.RenderUtils;
import net.minecraft.client.gui.widget.button.AbstractButton;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

public class TexturedButton extends AbstractButton {

    private final ResourceLocation resource;
    public int x;
    public int y;
    private final int width;
    private final int height;
    private final float uMin;
    private final float vMin;
    private final float uMax;
    private final float vMax;
    private final IPressable iPressable;

    public TexturedButton(ResourceLocation resource, int x, int y, int width, int height, float uMin, float vMin, float uMax, float vMax, IPressable iPressable) {
        super(x, y, width, height, new StringTextComponent(""));
        this.resource = resource;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.uMin = uMin;
        this.vMin = vMin;
        this.uMax = uMax;
        this.vMax = vMax;
        this.iPressable = iPressable;
    }

    @Override
    public void render(@NotNull MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks) {
        RenderUtils.renderTexturedRect(this.resource, this.x, this.y, this.width, this.height, this.uMin, this.vMin, this.uMax, this.vMax);
    }

    public void updateBounds(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void onPress() {
        this.iPressable.onPress(this);
    }

    public boolean isMouseOver(double pMouseX, double pMouseY) {
        return this.active && this.visible && pMouseX >= (double)this.x && pMouseY >= (double)this.y && pMouseX < (double)(this.x + this.width) && pMouseY < (double)(this.y + this.height);
    }

    public interface IPressable {
        void onPress(TexturedButton button);
    }
}
