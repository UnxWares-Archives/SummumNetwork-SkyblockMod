package fr.summumnetwork.skyblockmod.client.kami;

import static fr.summumnetwork.skyblockmod.client.kami.KamiModuleSettingsCategory.*;

public class KamiModuleSettings {

    private KamiModuleSettingsEntry.BooleanEntry isModuleEnabled = new KamiModuleSettingsEntry.BooleanEntry(GENERAL, true);
    private KamiModuleSettingsEntry.StringEntry moduleName = new KamiModuleSettingsEntry.StringEntry(GENERAL, "Default Name");
    private KamiModuleSettingsEntry.IntEntry x = new KamiModuleSettingsEntry.IntEntry(GENERAL, 0);
    private KamiModuleSettingsEntry.IntEntry y = new KamiModuleSettingsEntry.IntEntry(GENERAL, 0);
    private KamiModuleSettingsEntry.IntEntry width = new KamiModuleSettingsEntry.IntEntry(GENERAL, 0);
    private KamiModuleSettingsEntry.IntEntry height = new KamiModuleSettingsEntry.IntEntry(GENERAL, 0);
    private Flags[] flags = {};

    public KamiModuleSettingsEntry.BooleanEntry getIsModuleEnabled() {
        return isModuleEnabled;
    }

    public KamiModuleSettingsEntry.StringEntry getModuleName() {
        return moduleName;
    }

    public KamiModuleSettingsEntry.IntEntry getX() {
        return x;
    }

    public KamiModuleSettingsEntry.IntEntry getY() {
        return y;
    }

    public KamiModuleSettingsEntry.IntEntry getWidth() {
        return width;
    }

    public KamiModuleSettingsEntry.IntEntry getHeight() {
        return height;
    }

    public Flags[] getFlags() {
        return flags;
    }

    public static class Builder {
        private KamiModuleSettingsEntry.BooleanEntry isModuleEnabled;
        private KamiModuleSettingsEntry.StringEntry moduleName;
        private KamiModuleSettingsEntry.IntEntry x;
        private KamiModuleSettingsEntry.IntEntry y;
        private KamiModuleSettingsEntry.IntEntry width;
        private KamiModuleSettingsEntry.IntEntry height;
        private Flags[] flags;

        public Builder setModuleEnabled(KamiModuleSettingsEntry.BooleanEntry isModuleEnabled) {
            this.isModuleEnabled = isModuleEnabled;
            return this;
        }

        public Builder setModuleName(KamiModuleSettingsEntry.StringEntry moduleName) {
            this.moduleName = moduleName;
            return this;
        }

        public Builder setX(KamiModuleSettingsEntry.IntEntry x) {
            this.x = x;
            return this;
        }

        public Builder setY(KamiModuleSettingsEntry.IntEntry y) {
            this.y = y;
            return this;
        }

        public Builder setWidth(KamiModuleSettingsEntry.IntEntry width) {
            this.width = width;
            return this;
        }

        public Builder setHeight(KamiModuleSettingsEntry.IntEntry height) {
            this.height = height;
            return this;
        }

        public Builder setFlags(Flags[] flags) {
            this.flags = flags;
            return this;
        }

        public KamiModuleSettings build() {
            KamiModuleSettings settings = new KamiModuleSettings();
            settings.isModuleEnabled = this.isModuleEnabled;
            settings.moduleName = this.moduleName;
            settings.x = this.x;
            settings.y = this.y;
            settings.width = this.width;
            settings.height = this.height;
            settings.flags = this.flags;
            return settings;
        }
    }

    public enum Flags {
        STATIC_POS();
    }
}
