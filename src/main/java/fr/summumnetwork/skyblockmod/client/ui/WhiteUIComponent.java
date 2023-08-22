package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

public  class WhiteUIComponent extends UIComponent {

    public WhiteUIComponent(UINode parentContainer, int x, int y, int width, int height) {
        super(parentContainer, x, y, width, height);
    }

    @Override
    protected void initComponent() {

    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, int x, int y, int mouseX, int mouseY, float partialTicks) {
        matrixStack.popPose();

        RenderSystem.enableBlend();
        RenderSystem.disableTexture();
        RenderSystem.defaultBlendFunc();

        final Tessellator tessellator = Tessellator.getInstance();
        final BufferBuilder builder = tessellator.getBuilder();

        builder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        builder.vertex(x, y, 0).color(255, 0, 255, 255).endVertex();
        builder.vertex(x, y + this.height, 0).color(255, 0, 255, 255).endVertex();
        builder.vertex(x + this.width, y + this.height, 0).color(255, 0, 255, 255).endVertex();
        builder.vertex(x + this.width, y, 0).color(255, 0, 255, 255).endVertex();

        builder.end();
        WorldVertexBufferUploader.end(builder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();

        matrixStack.pushPose();
    }

    @Override
    public void mouseClicked(double mouseX, double mouseY, int button) {

    }
}
