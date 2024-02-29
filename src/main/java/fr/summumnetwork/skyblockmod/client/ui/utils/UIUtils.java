package fr.summumnetwork.skyblockmod.client.ui.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.shaders.ShaderEffect;
import fr.summumnetwork.skyblockmod.client.ui.shaders.ShadersEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

import java.awt.*;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class UIUtils {

    /**
     * Renders a textured rectangle on the screen.
     *
     * @param texture the texture to be rendered
     * @param x the x-coordinate of the top-left corner of the rectangle
     * @param y the y-coordinate of the top-left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public static void renderTexturedRect(UITexture texture, int x, int y, int width, int height) {
        drawTexturedRect(texture, x, y, width, height, 0, 0, 1, 1, 1f);
    }

    /**
     * Renders a textured rectangle on the screen.
     *
     * @param texture the texture to be rendered
     * @param x the x-coordinate of the top-left corner of the rectangle
     * @param y the y-coordinate of the top-left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public static void renderTexturedRect(UITexture texture, double x, double y, double width, double height) {
        drawTexturedRect(texture, x, y, width, height, 0, 0, 1, 1, 1f);
    }

    /**
     * Renders a textured rectangle on the screen.
     *
     * @param texture the texture to be rendered
     * @param x the x-coordinate of the top-left corner of the rectangle
     * @param y the y-coordinate of the top-left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @param alpha the alpha of render between 0-1F
     */
    public static void renderTexturedRect(UITexture texture, int x, int y, int width, int height, float alpha) {
        drawTexturedRect(texture, x, y, width, height, 0, 0, 1, 1, alpha);
    }

    /**
     * Renders a textured rectangle on the screen.
     *
     * @param texture the texture to be rendered
     * @param x the x-coordinate of the top-left corner of the rectangle
     * @param y the y-coordinate of the top-left corner of the rectangle
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @param alpha the alpha of render between 0-1F
     */
    public static void renderTexturedRect(UITexture texture, double x, double y, double width, double height, float alpha) {
        drawTexturedRect(texture, x, y, width, height, 0, 0, 1, 1, alpha);
    }

    /**
     * Renders a textured rectangle on the screen using the given texture and parameters.
     *
     * @param  texture   the texture to be used for rendering
     * @param  x         the x-coordinate of the top-left corner of the rectangle
     * @param  y         the y-coordinate of the top-left corner of the rectangle
     * @param  width     the width of the rectangle
     * @param  height    the height of the rectangle
     * @param  u         the starting u-coordinate of the texture to be rendered
     * @param  v         the starting v-coordinate of the texture to be rendered
     * @param  uWidth    the width of the texture segment to be rendered
     * @param  vHeight   the height of the texture segment to be rendered
     * @param  alpha     the alpha of render between 0-1F
     */
    public static void renderTexturedRect(UITexture texture, int x, int y, int width, int height, float u, float v, float uWidth, float vHeight, float alpha) {
        final float uMin = (float) (u / texture.getWidth());
        final float vMin = (float) (v / texture.getHeight());
        final float uMax = (float) ((u + uWidth) / texture.getWidth());
        final float vMax = (float) ((v + vHeight) / texture.getHeight());

        drawTexturedRect(texture, x, y, width, height, uMin, vMin, uMax, vMax, alpha);
    }

    /**
     * Renders a textured rectangle on the screen using the given texture and parameters.
     *
     * @param  texture   the texture to be used for rendering
     * @param  x         the x-coordinate of the top-left corner of the rectangle
     * @param  y         the y-coordinate of the top-left corner of the rectangle
     * @param  width     the width of the rectangle
     * @param  height    the height of the rectangle
     * @param  u         the starting u-coordinate of the texture to be rendered
     * @param  v         the starting v-coordinate of the texture to be rendered
     * @param  uWidth    the width of the texture segment to be rendered
     * @param  vHeight   the height of the texture segment to be rendered
     * @param  alpha     the alpha of render between 0-1F
     */
    public static void renderTexturedRect(UITexture texture, double x, double y, double width, double height, float u, float v, float uWidth, float vHeight, float alpha) {
        final float uMin = (float) (u / texture.getWidth());
        final float vMin = (float) (v / texture.getHeight());
        final float uMax = (float) ((u + uWidth) / texture.getWidth());
        final float vMax = (float) ((v + vHeight) / texture.getHeight());

        drawTexturedRect(texture, x, y, width, height, uMin, vMin, uMax, vMax, alpha);
    }

    /**
     * Renders a textured rectangle with rounded corners on the screen.
     *
     * @param  texture    the texture to be rendered on the rectangle
     * @param  x          the x-coordinate of the top-left corner of the rectangle
     * @param  y          the y-coordinate of the top-left corner of the rectangle
     * @param  width      the width of the rectangle
     * @param  height     the height of the rectangle
     * @param  alpha      the alpha of render between 0-1F
     * @param  radius     the radius of the rounded corners
     */
    public static void renderTexturedRoundedCornersRect(UITexture texture, int x, int y, int width, int height, float alpha, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", x, y);
        roundedRectShader.setUniform2f("rectSize", width, height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 1);
        roundedRectShader.setUniform1i("texture", 0); //DEFAULT OPENGL RENDERING

        drawTexturedRect(texture, x, y, width, height, 0, 0, 1, 1, alpha);

        roundedRectShader.release();
    }

    /**
     * Renders a textured rectangle with rounded corners on the screen.
     *
     * @param  texture    the texture to be applied to the rectangle
     * @param  x          the x-coordinate of the top-left corner of the rectangle
     * @param  y          the y-coordinate of the top-left corner of the rectangle
     * @param  width      the width of the rectangle
     * @param  height     the height of the rectangle
     * @param  alpha      the alpha of render between 0-1F
     * @param  radius     the radius of the rounded corners
     */
    public static void renderTexturedRoundedCornersRect(UITexture texture, double x, double y, double width, double height, float alpha, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", (float) x, (float) y);
        roundedRectShader.setUniform2f("rectSize", (float) width, (float) height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 1);
        roundedRectShader.setUniform1i("texture", 0); //DEFAULT OPENGL RENDERING

        drawTexturedRect(texture, x, y, width, height, 0, 0, 1, 1, alpha);

        roundedRectShader.release();
    }

    /**
     * Renders a textured rounded corners rectangle on the screen.
     *
     * @param  texture    the texture to be rendered
     * @param  x          the x-coordinate of the rectangle's position
     * @param  y          the y-coordinate of the rectangle's position
     * @param  width      the width of the rectangle
     * @param  height     the height of the rectangle
     * @param  u          the u-coordinate of the texture's starting position
     * @param  v          the v-coordinate of the texture's starting position
     * @param  uWidth     the width of the texture region to be rendered
     * @param  vHeight    the height of the texture region to be rendered
     * @param  alpha      the alpha of render between 0-1F
     * @param  radius     the radius of the rounded corner
     */
    public static void renderTexturedRoundedCornersRect(UITexture texture, int x, int y, int width, int height, float u, float v, float uWidth, float vHeight, float alpha, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", x, y);
        roundedRectShader.setUniform2f("rectSize", width, height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 1);
        roundedRectShader.setUniform1i("texture", 0); //DEFAULT OPENGL RENDERING

        final float uMin = (float) (u / texture.getWidth());
        final float vMin = (float) (v / texture.getHeight());
        final float uMax = (float) ((u + uWidth) / texture.getWidth());
        final float vMax = (float) ((v + vHeight) / texture.getHeight());

        drawTexturedRect(texture, x, y, width, height, uMin, vMin, uMax, vMax, alpha);

        roundedRectShader.release();
    }

    /**
     * Render a textured rectangle with rounded corners.
     *
     * @param  texture   the texture to be rendered
     * @param  x         the x-coordinate of the top-left corner of the rectangle
     * @param  y         the y-coordinate of the top-left corner of the rectangle
     * @param  width     the width of the rectangle
     * @param  height    the height of the rectangle
     * @param  u         the u-coordinate of the top-left corner of the texture region
     * @param  v         the v-coordinate of the top-left corner of the texture region
     * @param  uWidth    the width of the texture region
     * @param  vHeight   the height of the texture region
     * @param  alpha     the alpha of render between 0-1F
     * @param  radius    the radius of the rounded corners
     */
    public static void renderTexturedRoundedCornersRect(UITexture texture, double x, double y, double width, double height, float u, float v, float uWidth, float vHeight, float alpha, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", (float) x, (float) y);
        roundedRectShader.setUniform2f("rectSize", (float) width, (float) height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 1);
        roundedRectShader.setUniform1i("texture", 0); //DEFAULT OPENGL RENDERING

        final float uMin = (float) (u / texture.getWidth());
        final float vMin = (float) (v / texture.getHeight());
        final float uMax = (float) ((u + uWidth) / texture.getWidth());
        final float vMax = (float) ((v + vHeight) / texture.getHeight());

        drawTexturedRect(texture, x, y, width, height, uMin, vMin, uMax, vMax, alpha);

        roundedRectShader.release();
    }

    /**
     * Draws a textured rectangle on the screen.
     *
     * @param  texture  the texture to be drawn
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  uMin    the minimum U texture coordinate
     * @param  vMin    the minimum V texture coordinate
     * @param  uMax    the maximum U texture coordinate
     * @param  vMax    the maximum V texture coordinate
     * @param  alpha   the alpha of render between 0-1F
     */
    private static void drawTexturedRect(UITexture texture, double x, double y, double width, double height, float uMin, float vMin, float uMax, float vMax, float alpha) {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuffer();

        RenderSystem.color4f(1f, 1f, 1f, alpha);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        RenderSystem.enableTexture();
        RenderSystem.activeTexture(GL20.GL_TEXTURE0);
        Minecraft.getInstance().getTextureManager().bindTexture(texture.getTexture());

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);
        bufferBuilder.pos(x, y, 0).tex(uMin, vMin).endVertex();
        bufferBuilder.pos(x, y + height, 0).tex(uMin, vMax).endVertex();
        bufferBuilder.pos(x + width, y + height, 0).tex(uMax, vMax).endVertex();
        bufferBuilder.pos(x + width, y, 0).tex(uMax, vMin).endVertex();
        bufferBuilder.finishDrawing();
        WorldVertexBufferUploader.draw(bufferBuilder);

        RenderSystem.bindTexture(0);
        RenderSystem.disableBlend();
        RenderSystem.color4f(1f, 1f, 1f, 1f);
    }

    /**
     * Renders a colored rectangle on the screen.
     *
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     */
    public static void renderColoredRect(int x, int y, int width, int height, Color color) {
        drawColoredRect(x, y, width, height, color);
    }

    /**
     * Renders a colored rectangle on the screen.
     *
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     */
    public static void renderColoredRect(double x, double y, double width, double height, Color color) {
        drawColoredRect(x, y, width, height, color);
    }

    /**
     * Renders a colored rounded corners rectangle at the specified position with the specified dimensions.
     *
     * @param  x       the x-coordinate of the rectangle's position
     * @param  y       the y-coordinate of the rectangle's position
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     * @param  radius  the radius of the rounded corners
     */
    public static void renderColoredRoundedCornersRect(int x, int y, int width, int height, Color color, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", x, y);
        roundedRectShader.setUniform2f("rectSize", width, height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 0);
        roundedRectShader.setUniform4f("color", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.0f);

        drawColoredRect(x, y, width, height, color);

        roundedRectShader.release();
    }

    /**
     * Renders a colored rounded corners rectangle on the screen.
     *
     * @param  x      the x coordinate of the top-left corner of the rectangle
     * @param  y      the y coordinate of the top-left corner of the rectangle
     * @param  width  the width of the rectangle
     * @param  height the height of the rectangle
     * @param  color  the color of the rectangle
     * @param  radius the radius of the rounded corners
     */
    public static void renderColoredRoundedCornersRect(double x, double y, double width, double height, Color color, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", (float) x, (float) y);
        roundedRectShader.setUniform2f("rectSize", (float) width, (float) height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 0);
        roundedRectShader.setUniform4f("color", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.0f);

        drawColoredRect(x, y, width, height, color);

        roundedRectShader.release();
    }

    /**
     * Draws a colored rectangle on the screen.
     *
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     */
    private static void drawColoredRect(double x, double y, double width, double height, Color color) {
        float r = color.getRed() / 255.0F;
        float g = color.getGreen() / 255.0F;
        float b = color.getBlue() / 255.0F;

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuffer();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        bufferBuilder.pos(x, y, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.pos(x, y + height, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.pos(x + width, y + height, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.pos(x + width, y, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.finishDrawing();
        WorldVertexBufferUploader.draw(bufferBuilder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }

    /**
     * Renders a colored rectangle on the screen at the specified position and dimensions.
     *
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     * @param  alpha   the transparency level of the rectangle (0.0 - fully transparent, 1.0 - fully opaque)
     */
    public static void renderColoredRect(int x, int y, int width, int height, Color color, float alpha) {
        drawColoredRectWithAlpha(x, y, width, height, color, alpha);
    }

    /**
     * Renders a colored rectangle on the screen at the specified position and dimensions.
     *
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     * @param  alpha   the transparency level of the rectangle (0.0 - fully transparent, 1.0 - fully opaque)
     */
    public static void renderColoredRect(double x, double y, double width, double height, Color color, float alpha) {
        drawColoredRectWithAlpha(x, y, width, height, color, alpha);
    }

    /**
     * Renders a colored rounded corners rectangle on the screen.
     *
     * @param  x         the x-coordinate of the top-left corner of the rectangle
     * @param  y         the y-coordinate of the top-left corner of the rectangle
     * @param  width     the width of the rectangle
     * @param  height    the height of the rectangle
     * @param  color     the color of the rectangle
     * @param  alpha     the alpha value of the rectangle (transparency)
     * @param  radius    the radius of the rounded corners of the rectangle
     */
    public static void renderColoredRoundedCornersRect(int x, int y, int width, int height, Color color, float alpha, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", x, y);
        roundedRectShader.setUniform2f("rectSize", width, height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 0);
        roundedRectShader.setUniform4f("color", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, alpha);

        drawColoredRectWithAlpha(x, y, width, height, color, alpha);

        roundedRectShader.release();
    }

    /**
     * Render a colored rounded corners rectangle at the specified position and size.
     *
     * @param  x      the x-coordinate of the top-left corner of the rectangle
     * @param  y      the y-coordinate of the top-left corner of the rectangle
     * @param  width  the width of the rectangle
     * @param  height the height of the rectangle
     * @param  color  the color of the rectangle
     * @param  alpha  the transparency of the rectangle
     * @param  radius the radius of the rounded corners
     */
    public static void renderColoredRoundedCornersRect(double x, double y, double width, double height, Color color, float alpha, float radius) {
        final ShaderEffect roundedRectShader = ShadersEffects.ROUNDED_RECT.getShaderEffect();

        roundedRectShader.use();
        roundedRectShader.setUniform2f("rectPosition", (float) x, (float) y);
        roundedRectShader.setUniform2f("rectSize", (float) width, (float) height);
        roundedRectShader.setUniform1f("cornerRadius", radius);
        roundedRectShader.setUniform1i("useTex", 0);
        roundedRectShader.setUniform4f("color", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, alpha);

        drawColoredRectWithAlpha(x, y, width, height, color, alpha);

        roundedRectShader.release();
    }

    /**
     * Draws a colored rectangle with transparency.
     *
     * @param  x       the x-coordinate of the top-left corner of the rectangle
     * @param  y       the y-coordinate of the top-left corner of the rectangle
     * @param  width   the width of the rectangle
     * @param  height  the height of the rectangle
     * @param  color   the color of the rectangle
     * @param  alpha   the transparency value of the rectangle (0.0 - 1.0)
     */
    private static void drawColoredRectWithAlpha(double x, double y, double width, double height, Color color, float alpha) {
        float r = color.getRed() / 255.0F;
        float g = color.getGreen() / 255.0F;
        float b = color.getBlue() / 255.0F;

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuffer();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        bufferBuilder.pos(x, y, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.pos(x, y + height, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.pos(x + width, y + height, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.pos(x + width, y, 0).color(r, g, b, alpha).endVertex();
        bufferBuilder.finishDrawing();
        WorldVertexBufferUploader.draw(bufferBuilder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }

    /**
     * Renders a colored vertical line on the screen.
     *
     * @param  x      the x-coordinate of the starting point of the line
     * @param  y      the y-coordinate of the starting point of the line
     * @param  width  the width of the line
     * @param  height the height of the line
     * @param  color  the color of the line
     */
    public static void renderColoredVerticalLine(int x, int y, int width, int height, Color color) {
        drawColoredVerticalLine(x, y, width, height, color);
    }

    /**
     * Renders a colored vertical line on the screen.
     *
     * @param  x      the x-coordinate of the starting point of the line
     * @param  y      the y-coordinate of the starting point of the line
     * @param  width  the width of the line
     * @param  height the height of the line
     * @param  color  the color of the line
     */
    public static void renderColoredVerticalLine(double x, double y, double width, double height, Color color) {
        drawColoredVerticalLine(x, y, width, height, color);
    }

    /**
     * Draws a colored vertical line on the screen.
     *
     * @param  x       the x-coordinate of the starting point
     * @param  y       the y-coordinate of the starting point
     * @param  width   the width of the line
     * @param  height  the height of the line
     * @param  color   the color of the line
     */
    private static void drawColoredVerticalLine(double x, double y, double width, double height, Color color) {
        float r = color.getRed() / 255.0F;
        float g = color.getGreen() / 255.0F;
        float b = color.getBlue() / 255.0F;

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuffer();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableTexture();
        RenderSystem.lineWidth((float) width);

        bufferBuilder.begin(GL11.GL_LINES, DefaultVertexFormats.POSITION_COLOR);
        bufferBuilder.pos(x, y, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.pos(x, y + height, 0).color(r, g, b, 1.0f).endVertex();
        bufferBuilder.finishDrawing();
        WorldVertexBufferUploader.draw(bufferBuilder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }
}
