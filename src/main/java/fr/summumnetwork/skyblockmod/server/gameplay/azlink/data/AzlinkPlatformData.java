package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.util.Objects;

public class AzlinkPlatformData {

    private final AzlinkPlatformType type;
    private final String name;
    private final String version;

    public AzlinkPlatformData(AzlinkPlatformType type, AzlinkPlatformInfo info) {
        this.type = type;
        this.name = info.getName();
        this.version = info.getVersion();
    }

    public AzlinkPlatformType getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }

    public enum AzlinkPlatformType {

        FORGE("Forge");

        private final String name;

        AzlinkPlatformType(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }
    }

    public static class AzlinkPlatformInfo {

        private final String name;
        private final String version;

        public AzlinkPlatformInfo(String name, String version) {
            this.name = Objects.requireNonNull(name, "name");
            this.version = Objects.requireNonNull(version, "version");
        }

        public String getName() {
            return this.name;
        }

        public String getVersion() {
            return this.version;
        }

        @Override
        public String toString() {
            return "PlatformInfo{name='" + this.name + "', version='" + this.version + "'}";
        }
    }
}
