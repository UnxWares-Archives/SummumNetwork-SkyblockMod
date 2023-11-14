package fr.summumnetwork.skyblockmod.server.gameplay.api.responses;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class ManifestResponse extends GameApiResponse {

    private String name;
    private String version;
    private String description;
    private String launchPath;
    private Authentication authentication;
    private String defaultLocale;

    static class Authentication {
        private boolean required;
        private String type;

        public boolean isRequired() {
            return required;
        }

        public String getType() {
            return type;
        }
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    public String getDescription() {
        return description;
    }

    public String getLaunchPath() {
        return launchPath;
    }

    public Authentication getAuthentication() {
        return authentication;
    }

    public String getDefaultLocale() {
        return defaultLocale;
    }
}
