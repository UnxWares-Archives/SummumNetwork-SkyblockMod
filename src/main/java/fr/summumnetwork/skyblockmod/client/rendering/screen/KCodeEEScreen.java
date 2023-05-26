package fr.summumnetwork.skyblockmod.client.rendering.screen;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.platform.GlStateManager;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;
import org.lwjgl.opengl.GL30;

public class KCodeEEScreen extends Screen {

    private int scaledWidth;
    private int scaledHeight;
    private int currentTick;
    private int textureIndex;

    public KCodeEEScreen() {
        super(new TranslationTextComponent("screen.summumskyblockmod.kcodeee"));
    }

    @Override
    protected void init() {
        this.scaledWidth = this.minecraft.getWindow().getGuiScaledWidth();
        this.scaledHeight = this.minecraft.getWindow().getGuiScaledHeight();
        this.currentTick = 0;
        this.textureIndex = 0;
    }

    @Override
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks) {
        drawBackground(pMatrixStack);
        super.render(pMatrixStack, pMouseX, pMouseY, pPartialTicks);
    }

    @Override
    public void tick() {
        super.tick();
        this.currentTick++;
        if (this.currentTick % 20 == 0) {
            this.textureIndex++;
            if (this.textureIndex > 1) this.textureIndex = 0;
        }
    }

    private void drawBackground(MatrixStack matrixStack) {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuilder();

        GlStateManager._enableBlend();
        GlStateManager._blendFunc(GL30.GL_SRC_ALPHA, GL30.GL_ONE_MINUS_SRC_ALPHA);

        minecraft.getTextureManager().bind(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/ee/kcode-" + this.textureIndex + ".png"));

        bufferBuilder.begin(7, DefaultVertexFormats.POSITION_TEX);
        bufferBuilder.vertex(0, 0, 0).uv(0, 0).endVertex();
        bufferBuilder.vertex(0, scaledHeight, 0).uv(0, 1).endVertex();
        bufferBuilder.vertex(scaledWidth, scaledHeight, 0).uv(1, 1).endVertex();
        bufferBuilder.vertex(scaledWidth, 0, 0).uv(1, 0).endVertex();
        tessellator.end();

        GlStateManager._bindTexture(0);
        GlStateManager._disableBlend();
    }
}
