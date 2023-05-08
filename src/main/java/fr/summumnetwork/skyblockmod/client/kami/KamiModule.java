package fr.summumnetwork.skyblockmod.client.kami;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;

import java.io.IOException;

public abstract class KamiModule implements IKamiModule {

    protected Tessellator tessellator = Tessellator.getInstance();
    protected BufferBuilder bufferBuilder = tessellator.getBuilder();

    protected boolean isModuleEnabled;
    protected String moduleName;
    protected int x;
    protected int y;
    protected int width;
    protected int height;

    protected void loadSettings(KamiModuleSettings settings) {
        this.isModuleEnabled = settings.getIsModuleEnabled().getEntry();
        this.moduleName = settings.getModuleName().getEntry();
        this.x = settings.getX().getEntry();
        this.y = settings.getY().getEntry();
        this.width = settings.getWidth().getEntry();
        this.height = settings.getHeight().getEntry();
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
                        .build());
    }
}
