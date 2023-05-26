package fr.summumnetwork.skyblockmod.client.kami.impl.debug;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.debug.ClientDebugManager;
import fr.summumnetwork.skyblockmod.client.kami.*;
import fr.summumnetwork.skyblockmod.client.rendering.RenderUtils;
import fr.summumnetwork.skyblockmod.client.rendering.font.FontRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

import java.awt.*;
import java.io.IOException;

public class DebugMenuKamiModule extends KamiModule {

    private final ClientDebugManager clientDebugManager = SkyblockMod.getClientManager().getClientDebugManager();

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
    public void renderOverlay(RenderGameOverlayEvent.Pre e) {
        RenderUtils.renderTexturedRect(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/debug/debug_menu.png"), this.x, this.y ,this.width, this.height, 0f, 0f, 1f, 1f);

        if (this.clientDebugManager.getSelectedCategory() == null) this.renderCategories(e.getMatrixStack());
        else this.renderCategoryEntries(e.getMatrixStack());
    }

    private void renderCategories(MatrixStack matrixStack) {
        RenderUtils.renderColoredRect(this.x, this.y + this.height, this.width, this.clientDebugManager.getCategoriesHeight(), Color.DARK_GRAY, 0.6f);
        RenderUtils.renderColoredRect(this.x, this.y + this.height + this.clientDebugManager.getSelectedCategoryIndex() * this.clientDebugManager.getEntryHeight(), this.width, this.clientDebugManager.getEntryHeight(), new Color(235, 64, 52), 0.4f);

        this.clientDebugManager.getDebugCategories().forEach((entry) -> {
            matrixStack.pushPose();
            matrixStack.translate(this.x, this.y + this.height +
                    this.clientDebugManager.getEntryHeight() * this.clientDebugManager.getDebugCategories().indexOf(entry), 0);

            FontRenderer.drawString(matrixStack, RenderUtils.fontManager, " > " + entry.getName(), 0, 0, 0.06f, Color.WHITE);

            matrixStack.translate(0, 0, 0);
            matrixStack.popPose();
        });
    }

    private void renderCategoryEntries(MatrixStack matrixStack) {
        RenderUtils.renderColoredRect(this.x, this.y + this.height, this.width, this.clientDebugManager.getSelectedEntriesHeight(), Color.DARK_GRAY, 0.6f);
        RenderUtils.renderColoredRect(this.x ,this.y + this.height + this.clientDebugManager.getSelectedEntryIndex() * this.clientDebugManager.getEntryHeight(), this.width, this.clientDebugManager.getEntryHeight(), new Color(235, 64, 52), 0.4f);

        this.clientDebugManager.getSelectedCategory().getEntries().forEach((entry) -> {
            matrixStack.pushPose();
            matrixStack.translate(this.x, this.y + this.height +
                    this.clientDebugManager.getEntryHeight() * this.clientDebugManager.getSelectedCategory().getEntries().indexOf(entry), 0);

            FontRenderer.drawString(matrixStack, RenderUtils.fontManager, "> " + entry.getName(), 0, 0, 0.06f, Color.LIGHT_GRAY);

            matrixStack.translate(0, 0, 0);
            matrixStack.popPose();
        });
    }

    @Override
    public String getId() {
        return KamiModulesRegistry.DEBUG_MENU.getId();
    }

    @Override
    public KamiModuleSettings getDefaultSettings() {
        return new KamiModuleSettings.Builder()
                .setModuleEnabled(new KamiModuleSettingsEntry.BooleanEntry(KamiModuleSettingsCategory.GENERAL, false))
                .setModuleName(new KamiModuleSettingsEntry.StringEntry(KamiModuleSettingsCategory.GENERAL, "Debug Menu"))
                .setX(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 50))
                .setY(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 50))
                .setWidth(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 100))
                .setHeight(new KamiModuleSettingsEntry.IntEntry(KamiModuleSettingsCategory.GENERAL, 30))
                .setFlags(new KamiModuleSettings.Flags[]{})
                .build();
    }
}
