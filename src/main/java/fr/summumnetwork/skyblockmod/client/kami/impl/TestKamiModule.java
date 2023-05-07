package fr.summumnetwork.skyblockmod.client.kami.impl;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.client.kami.*;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL40;

import java.io.IOException;

public class TestKamiModule extends KamiModule {

    @Override
    public void onLoad() {

    }

    @Override
    public void onUnload() {
        try {
            this.saveSettings();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void renderOverlay(RenderGameOverlayEvent e) {
        AbstractGui.fill(e.getMatrixStack(), 100, 120, 140, 160, 0xFFFFFFFF);
    }

    private static void drawRect(int minX, int minY, int maxX, int maxY, int color)
    {
        if (minX < maxX)
        {
            int i = minX;
            minX = maxX;
            maxX = i;
        }

        if (minY < maxY)
        {
            int j = minY;
            minY = maxY;
            maxY = j;
        }

        float f3 = (float)(color >> 24 & 255) / 255.0F;
        float f = (float)(color >> 16 & 255) / 255.0F;
        float f1 = (float)(color >> 8 & 255) / 255.0F;
        float f2 = (float)(color & 255) / 255.0F;
        BufferBuilder bufferbuilder = Tessellator.getInstance().getBuilder();
        RenderSystem.enableBlend();
        RenderSystem.disableTexture();
        RenderSystem.defaultBlendFunc();
        bufferbuilder.begin(7, DefaultVertexFormats.POSITION_COLOR);
        bufferbuilder.vertex((float)minX, (float)maxY, 0.0F).color(f, f1, f2, f3).endVertex();
        bufferbuilder.vertex((float)maxX, (float)maxY, 0.0F).color(f, f1, f2, f3).endVertex();
        bufferbuilder.vertex((float)maxX, (float)minY, 0.0F).color(f, f1, f2, f3).endVertex();
        bufferbuilder.vertex((float)minX, (float)minY, 0.0F).color(f, f1, f2, f3).endVertex();
        bufferbuilder.end();
        WorldVertexBufferUploader.end(bufferbuilder);
        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }

    @Override
    public String getId() {
        return KamiModulesRegistry.TEST.getId();
    }

    @Override
    public KamiModuleSettings getDefaultSettings() {
        return new KamiModuleSettings.Builder()
                .setModuleName(new KamiModuleSettingsEntry.StringEntry(KamiModuleSettingsCategory.GENERAL, "Test Module"))
                .setX(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 10))
                .setY(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 10))
                .setWidth(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 100))
                .setHeight(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 100))
                .build();
    }
}
