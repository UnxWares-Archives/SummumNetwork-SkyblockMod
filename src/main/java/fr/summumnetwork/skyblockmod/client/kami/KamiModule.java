package fr.summumnetwork.skyblockmod.client.kami;

import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;

import java.io.IOException;

public abstract class KamiModule implements IKamiModule {

    protected KamiModulesManager modulesManager = SkyblockMod.getClientManager().getKamiModulesManager();
    protected Tessellator tessellator = Tessellator.getInstance();
    protected BufferBuilder bufferBuilder = tessellator.getBuilder();

    public boolean isModuleEnabled;
    public String moduleName;
    public KamiModuleSettings.Flags[] flags;
    public int x;
    public int y;
    public int width;
    public int height;

    protected void loadSettings(KamiModuleSettings settings) {
        this.isModuleEnabled = settings.getIsModuleEnabled().getEntry();
        this.moduleName = getDefaultSettings().getModuleName().getEntry();
        this.flags = getDefaultSettings().getFlags();
        this.x = this.modulesManager.hasModuleFlag(getId(), KamiModuleSettings.Flags.STATIC_POS) ? getDefaultSettings().getX().getEntry() : settings.getX().getEntry();
        this.y = this.modulesManager.hasModuleFlag(getId(), KamiModuleSettings.Flags.STATIC_POS) ? getDefaultSettings().getY().getEntry() : settings.getY().getEntry();
        this.width = getDefaultSettings().getWidth().getEntry();
        this.height = getDefaultSettings().getHeight().getEntry();
    }

    protected void saveSettings() throws IOException {
        SkyblockMod.getClientManager().getKamiModulesManager().getKamiSettingsManager().saveConfigFile(getId(),
                new KamiModuleSettings.Builder()
                        .setModuleEnabled(new KamiModuleSettingsEntry.BooleanEntry(KamiModuleSettingsCategory.GENERAL, this.isModuleEnabled))
                        .setModuleName(new KamiModuleSettingsEntry.StringEntry(KamiModuleSettingsCategory.GENERAL, this.moduleName))
                        .setX(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, this.x))
                        .setY(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, this.y))
                        .setWidth(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, this.width))
                        .setHeight(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, this.height))
                        .setFlags(this.flags)
                        .build());
    }

    public void displayModuleBorder() {
        if (!isModuleEnabled) return;

        RenderSystem.enableBlend();
        RenderSystem.disableTexture();
        RenderSystem.defaultBlendFunc();
        RenderSystem.lineWidth(1.8f);

        this.bufferBuilder.begin(GL11.GL_LINES, DefaultVertexFormats.POSITION_COLOR);

        //TOP LINE
        this.bufferBuilder.vertex(this.x, this.y, 0).color(184, 65, 45, 255).endVertex();
        this.bufferBuilder.vertex(this.x + this.width, this.y, 0).color(184, 65, 45, 255).endVertex();

        //LEFT LINE
        this.bufferBuilder.vertex(this.x, this.y, 0).color(184, 65, 45, 255).endVertex();
        this.bufferBuilder.vertex(this.x, this.y + this.height, 0).color(184, 65, 45, 255).endVertex();

        //RIGHT LINE
        this.bufferBuilder.vertex(this.x + this.width, this.y, 0).color(184, 65, 45, 255).endVertex();
        this.bufferBuilder.vertex(this.x + this.width, this.y + this.height, 0).color(184, 65, 45, 255).endVertex();

        //BOTTOM LINE
        this.bufferBuilder.vertex(this.x, this.y + this.height, 0).color(184, 65, 45, 255).endVertex();
        this.bufferBuilder.vertex(this.x + this.width, this.y + this.height, 0).color(184, 65, 45, 255).endVertex();

        this.bufferBuilder.end();
        WorldVertexBufferUploader.end(this.bufferBuilder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();
    }
}
