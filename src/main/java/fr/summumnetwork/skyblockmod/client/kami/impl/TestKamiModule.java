package fr.summumnetwork.skyblockmod.client.kami.impl;

import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.client.kami.*;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;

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
    public void renderOverlay(RenderGameOverlayEvent.Post e) {
        RenderSystem.enableBlend();
        RenderSystem.disableTexture();
        RenderSystem.defaultBlendFunc();

        this.bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);

        this.bufferBuilder.vertex(this.x, this.y, 0).color(255, 255, 255, 255).endVertex();
        this.bufferBuilder.vertex(this.x, this.y + this.height, 0).color(255, 255, 255, 255).endVertex();;
        this.bufferBuilder.vertex(this.x + this.width, this.y + this.height, 0).color(255, 255, 255, 255).endVertex();
        this.bufferBuilder.vertex(this.x + this.width, this.y, 0).color(255, 255, 255, 255).endVertex();

        this.bufferBuilder.end();
        WorldVertexBufferUploader.end(this.bufferBuilder);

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
                .setModuleEnabled(new KamiModuleSettingsEntry.BooleanEntry(KamiModuleSettingsCategory.GENERAL, true))
                .setModuleName(new KamiModuleSettingsEntry.StringEntry(KamiModuleSettingsCategory.GENERAL, "Test Module"))
                .setX(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 10))
                .setY(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 10))
                .setWidth(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 100))
                .setHeight(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 100))
                .build();
    }
}
