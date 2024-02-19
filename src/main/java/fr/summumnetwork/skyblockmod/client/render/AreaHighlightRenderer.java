package fr.summumnetwork.skyblockmod.client.render;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.IVertexBuilder;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.client.event.RenderWorldLastEvent;

import java.awt.*;

public class AreaHighlightRenderer {

    public static void onWorldRender(RenderWorldLastEvent e) {
        AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();
        if (areaManager == null || areaManager.getAreas().isEmpty()) return;

        MatrixStack matrixStack = e.getMatrixStack();
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.depthMask(false);
        RenderSystem.lineWidth(30.0f);

        Vector3d camera = mc.gameRenderer.getActiveRenderInfo().getProjectedView();

        matrixStack.push();
        matrixStack.translate(-camera.x, -camera.y, -camera.z);

        IRenderTypeBuffer.Impl buffer = mc.getRenderTypeBuffers().getBufferSource();
        IVertexBuilder builder = buffer.getBuffer(RenderType.getLines());

        Color color = ColorUtils.SPECIAL_ORANGE.getColor();
        float r = (color.getRed() / 255f);
        float g = (color.getGreen() / 255f);
        float b = (color.getBlue() / 255f);

        areaManager.getAreas().stream().filter(Area::isHighlighted).forEach(area -> {
            Vector3d min = new Vector3d(
                    Math.min(area.getaPosition().getX(), area.getbPosition().getX()),
                    Math.min(area.getaPosition().getY(), area.getbPosition().getY()),
                    Math.min(area.getaPosition().getZ(), area.getbPosition().getZ()));
            Vector3d max = new Vector3d(
                    Math.max(area.getaPosition().getX(), area.getbPosition().getX()),
                    Math.max(area.getaPosition().getY(), area.getbPosition().getY()),
                    Math.max(area.getaPosition().getZ(), area.getbPosition().getZ()));
            WorldRenderer.drawBoundingBox(matrixStack, builder, min.getX(), min.getY(), min.getZ(), max.getX(), max.getY(), max.getZ(), r, g, b,1f);
        });

        matrixStack.pop();
        buffer.finish(RenderType.getLines());
    }
}
