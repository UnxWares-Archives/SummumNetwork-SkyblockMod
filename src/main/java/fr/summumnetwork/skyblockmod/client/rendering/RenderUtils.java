package fr.summumnetwork.skyblockmod.client.rendering;

import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.rendering.font.FontManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

import java.awt.*;

public class RenderUtils {

    private static final Minecraft minecraft = Minecraft.getInstance();
    public static final FontManager fontManager = SkyblockMod.getClientManager().getFontManager();

    public static void renderTexturedRect(ResourceLocation resource, int x, int y, int width, int height, float uMin, float vMin, float uMax, float vMax) {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuilder();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableTexture();
        minecraft.getTextureManager().bind(resource);

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);
        bufferBuilder.vertex(x, y, 0).uv(uMin, vMin).endVertex();
        bufferBuilder.vertex(x, y + height, 0).uv(uMin, vMax).endVertex();
        bufferBuilder.vertex(x + width, y + height, 0).uv(uMax, vMax).endVertex();
        bufferBuilder.vertex(x + width, y, 0).uv(uMax, vMin).endVertex();
        bufferBuilder.end();
        WorldVertexBufferUploader.end(bufferBuilder);

        RenderSystem.bindTexture(0);
        RenderSystem.disableBlend();
    }

    public static void renderColoredRect(int x, int y, int width, int height, Color color) {
        float r = color.getRed() / 255.0F;
        float g = color.getGreen() / 255.0F;
        float b = color.getBlue() / 255.0F;

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuilder();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        bufferBuilder.vertex(x, y, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.vertex(x, y + height, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.vertex(x + width, y + height, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.vertex(x + width, y, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.end();
        WorldVertexBufferUploader.end(bufferBuilder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }

    public static void renderColoredRect(int x, int y, int width, int height, Color color, float alpha) {
        float r = color.getRed() / 255.0F;
        float g = color.getGreen() / 255.0F;
        float b = color.getBlue() / 255.0F;

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuilder();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        bufferBuilder.vertex(x, y, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.vertex(x, y + height, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.vertex(x + width, y + height, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.vertex(x + width, y, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.end();
        WorldVertexBufferUploader.end(bufferBuilder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }
}
