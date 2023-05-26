package fr.summumnetwork.skyblockmod.client.kami;

public enum KamiModuleSettingsCategory {

    GENERAL("Général");

    private final String displayName;

    KamiModuleSettingsCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
