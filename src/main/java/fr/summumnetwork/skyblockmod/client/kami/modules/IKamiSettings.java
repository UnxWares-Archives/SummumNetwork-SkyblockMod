package fr.summumnetwork.skyblockmod.client.kami.modules;

import fr.summumnetwork.skyblockmod.SkyblockMod;

import java.util.HashMap;
import java.util.Map;

public interface IKamiSettings {

    public Map<Enum, Boolean> moduleSettings = new HashMap<>();
    public default Map<Enum, Boolean> getModuleSettings() {
        return moduleSettings;
    }

    public void registerSettings();

    public default boolean settingExist(Enum setting) {
        return getModuleSettings().get(setting) != null;
    }

    public default void enableSetting(Enum setting) {
        SkyblockMod.LOGGER.info("Enabling .................");
        if (!settingExist(setting)) return;
        if (getModuleSettings().get(setting)) return;
        getModuleSettings().replace(setting, true);
    }

    public default void disableSetting(Enum setting) {
        if (!settingExist(setting)) return;
        if (!getModuleSettings().get(setting)) return;
        getModuleSettings().replace(setting, false);
    }
}
