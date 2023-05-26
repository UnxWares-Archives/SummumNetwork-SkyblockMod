package fr.summumnetwork.skyblockmod.client.kami;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.rendering.screen.kami.KamiMainScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;

public class KamiModulesManager {

    private final KamiSettingsManager kamiSettingsManager = new KamiSettingsManager();
    private final HashMap<String, KamiModule> registeredModules = Maps.newHashMap();

    private boolean isEditModeEnabled = false;

    public void loadModules() {
        SkyblockMod.LOGGER.info("[Kami] -> Chargement des Modules !");

        KamiModulesRegistry.stream().forEach(module -> {
            if (module.isDebugModule() && !SkyblockMod.DEBUG_MODE) return;
            registeredModules.put(module.getId(), module.getKamiModule());
        });

        registeredModules.forEach((id, module) -> module.onLoad());

        this.loadModulesSettings();
    }

    private void loadModulesSettings() {
        registeredModules.forEach((id, module) -> {
            try {
                module.loadSettings(kamiSettingsManager.loadConfigFile(id));
            } catch (IOException e) {
                SkyblockMod.LOGGER.warn("[Kami] Erreur est survenue pendant la recuperation du module (" + id + ")");
            }
        });
    }

    public boolean isModuleEnabled(String id) {
        return registeredModules.get(id).isModuleEnabled;
    }

    public void enableModule(String id) {
        registeredModules.get(id).isModuleEnabled = true;
        this.saveModule(id);
    }

    public void disableModule(String id) {
        registeredModules.get(id).isModuleEnabled = false;
        this.saveModule(id);
    }

    public void saveModule(String id) {
        try {
            registeredModules.get(id).saveSettings();
        } catch (IOException e) {
            e.printStackTrace();
            SkyblockMod.LOGGER.warn("[Kami] Erreur est survenue pendant le sauvegarde du module (" + id + ")");
        }
    }

    public boolean hasModuleFlag(String id, KamiModuleSettings.Flags flag) {
        return Arrays.stream(registeredModules.get(id).flags)
                .anyMatch(flags -> flags == flag);
    }

    public void renderGameOverlay(RenderGameOverlayEvent.Pre e) {
        if (e.getType() == RenderGameOverlayEvent.ElementType.CROSSHAIRS && this.isEditModeEnabled) e.setCanceled(true);
        if (e.getType() != RenderGameOverlayEvent.ElementType.ALL) return;

        registeredModules.forEach((id, module) -> {
            if (!module.isModuleEnabled) return;
            module.renderOverlay(e);
        });
    }

    public HashMap<String, KamiModule> getRegisteredModules() {
        return registeredModules;
    }

    public KamiSettingsManager getKamiSettingsManager() {
        return kamiSettingsManager;
    }

    public void showKamiMainScreen() {
        this.isEditModeEnabled = true;
        Minecraft.getInstance().setScreen(new KamiMainScreen());
    }

    public void enableCrosshairs() {
        this.isEditModeEnabled = false;
    }
}
