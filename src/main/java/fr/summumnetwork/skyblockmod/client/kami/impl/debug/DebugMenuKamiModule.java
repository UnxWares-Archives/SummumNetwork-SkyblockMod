package fr.summumnetwork.skyblockmod.client.kami.impl.debug;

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
    private final int categoryHeight = 10;

    private int categoriesHeight;

    @Override
    public void onLoad() {
        this.categoriesHeight = clientDebugManager.getCategoryEntries().size() * this.categoryHeight;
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
        RenderUtils.renderColoredRect(this.x, this.y + this.height, this.width, this.categoriesHeight, Color.DARK_GRAY, 0.6f);

        RenderUtils.renderColoredRect(this.x, this.y + this.height + this.clientDebugManager.getSelectedCategory() * this.categoryHeight, this.width, this.categoryHeight, new Color(235, 64, 52), 0.4f);

        this.clientDebugManager.getCategoryEntries().forEach((entry) -> {
            e.getMatrixStack().pushPose();
            e.getMatrixStack().translate(this.x, this.y + this.height +
                    this.categoryHeight * this.clientDebugManager.getCategoryEntries().indexOf(entry), 0);

            FontRenderer.drawString(e.getMatrixStack(), RenderUtils.fontManager, " > " + entry.getName(), 0, 0, 0.06f, Color.WHITE);

            e.getMatrixStack().translate(0, 0, 0);
            e.getMatrixStack().popPose();
        });
        //System.out.println("Selected Category: " + this.clientDebugManager.getSelectedCategory());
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
