package fr.summumnetwork.skyblockmod.client.kami;

public class KamiModuleSettingsEntry {

    public static class StringEntry {

        private final KamiModuleSettingsCategory category;
        private final String entry;

        public StringEntry(KamiModuleSettingsCategory category, String entry) {
            this.category = category;
            this.entry = entry;
        }

        public KamiModuleSettingsCategory getCategory() {
            return category;
        }

        public String getEntry() {
            return entry;
        }
    }

    public static class IntEntry {

        private final KamiModuleSettingsCategory category;
        private final int entry;

        public IntEntry(KamiModuleSettingsCategory category, int entry) {
            this.category = category;
            this.entry = entry;
        }

        public KamiModuleSettingsCategory getCategory() {
            return category;
        }

        public int getEntry() {
            return entry;
        }
    }

    public static class FloatEntry {

        private final KamiModuleSettingsCategory category;
        private final float entry;

        public FloatEntry(KamiModuleSettingsCategory category, float entry) {
            this.category = category;
            this.entry = entry;
        }

        public KamiModuleSettingsCategory getCategory() {
            return category;
        }

        public float getEntry() {
            return entry;
        }
    }

    public static class BooleanEntry {

        private final KamiModuleSettingsCategory category;
        private final boolean entry;

        public BooleanEntry(KamiModuleSettingsCategory category, boolean entry) {
            this.category = category;
            this.entry = entry;
        }

        public KamiModuleSettingsCategory getCategory() {
            return category;
        }

        public boolean getEntry() {
            return entry;
        }
    }

}
