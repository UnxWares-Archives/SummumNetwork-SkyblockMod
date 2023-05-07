package fr.summumnetwork.skyblockmod.client.kami;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

import java.io.IOException;
import java.util.HashMap;

public class KamiModulesManager {

    private final KamiSettingsManager kamiSettingsManager = new KamiSettingsManager();
    private final HashMap<String, KamiModule> registeredModules = Maps.newHashMap();

    public void loadModules() {
        SkyblockMod.LOGGER.info("[Kami] -> Chargement des Modules !");

        KamiModulesRegistry.stream().forEach(module -> {
            registeredModules.put(module.getId(), module.getKamiModule());
        });

        registeredModules.forEach((id, module) -> {
            module.onLoad();
        });

        this.loadModulesSettings();
    }

    private void loadModulesSettings() {
        registeredModules.forEach((id, module) -> {
            try {
                module.loadSettings(kamiSettingsManager.loadConfigFile(id));
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    public void saveModuleSettings(String id) {
        try {
            registeredModules.get(id).saveSettings();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void renderGameOverlay(RenderGameOverlayEvent e) {
        registeredModules.forEach((id, module) -> module.renderOverlay(e));
    }

    public KamiSettingsManager getKamiSettingsManager() {
        return kamiSettingsManager;
    }
}
