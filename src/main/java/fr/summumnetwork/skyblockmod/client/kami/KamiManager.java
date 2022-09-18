package fr.summumnetwork.skyblockmod.client.kami;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.modules.IKamiModule;
import fr.summumnetwork.skyblockmod.client.kami.modules.IKamiSettings;
import fr.summumnetwork.skyblockmod.client.kami.modules.KamiFPSModule;
import fr.summumnetwork.skyblockmod.core.config.ModConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

import java.util.HashMap;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class KamiManager {

    public static final Map<Class<? extends IKamiModule>, Boolean> kamiModules = new HashMap<Class<? extends IKamiModule>, Boolean>();

    public static void register() {
        registerModule(KamiFPSModule.class);
    }

    public static void registerModule(Class<? extends IKamiModule> module) {
        kamiModules.put(module, false);
        if (IKamiSettings.class.isAssignableFrom(module)) {
            try {
                IKamiSettings kamiSettings = (IKamiSettings) module.newInstance();
                kamiSettings.registerSettings();
            } catch (InstantiationException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void loadModules() {
        kamiModules.forEach((module, isActive) -> {
            if (isActive) return;

            try {
                kamiModules.replace(module, ModConfig.CLIENT.getKamiModules().get(module).get());

                if (IKamiSettings.class.isAssignableFrom(module)) {
                    IKamiSettings kamiSettings = (IKamiSettings) module.newInstance();

                    kamiSettings.getModuleSettings().forEach((setting, state) -> {
                        kamiSettings.getModuleSettings().replace(setting, ModConfig.CLIENT.getKamiSettings().get(setting).get());
                    });
                }

            } catch (InstantiationException | IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public static void renderOverlay(RenderGameOverlayEvent.Post e) {
        kamiModules.forEach((module, isActive) -> {
            if (!isActive) return;
            try {
                IKamiModule kamiModule = module.newInstance();

                kamiModule.renderOverlay(e);
            } catch (InstantiationException | IllegalAccessException ex) {
                SkyblockMod.LOGGER.error("Failed to load: " + module);
            }

        });
    }

    public static boolean moduleExist(Class<? extends IKamiModule> module) { return kamiModules.get(module) != null; }

    public static void enableModule(Class<? extends IKamiModule> module) {
        if (!moduleExist(module)) return;
        if (kamiModules.get(module)) return;
        kamiModules.replace(module, true);
        ModConfig.CLIENT.getKamiModules().get(module).set(true);
    }

    public static void disableModule(Class<? extends IKamiModule> module) {
        if (!moduleExist(module)) return;
        if (!kamiModules.get(module)) return;
        kamiModules.replace(module, false);
        ModConfig.CLIENT.getKamiModules().get(module).set(false);
    }

    public static void enableSetting(Class<? extends IKamiModule> module, Enum setting) {
        if (!moduleExist(module)) return;
        if (!IKamiSettings.class.isAssignableFrom(module)) return;
        try {
            IKamiSettings kamiSettings = (IKamiSettings) module.newInstance();

            kamiSettings.enableSetting(setting);
            ModConfig.CLIENT.getKamiSettings().get(setting).set(true);
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void disableSetting(Class<? extends IKamiModule> module, Enum setting) {
        if (!moduleExist(module)) return;
        if (!IKamiSettings.class.isAssignableFrom(module)) return;
        try {
            IKamiSettings kamiSettings = (IKamiSettings) module.newInstance();

            kamiSettings.disableSetting(setting);
            ModConfig.CLIENT.getKamiSettings().get(setting).set(false);
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
