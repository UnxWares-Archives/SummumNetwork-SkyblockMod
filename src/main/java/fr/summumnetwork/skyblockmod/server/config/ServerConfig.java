package fr.summumnetwork.skyblockmod.server.config;

public class ServerConfig {

    private final String gameApiUrl;
    private final String gameApiUserAgent;
    private final String applicationId;
    private final String applicationSecret;

    public ServerConfig() {
        this.gameApiUrl = "http://apiHost/";
        this.gameApiUserAgent = "UserAgent";
        this.applicationId = "yourGameApiApplicationID";
        this.applicationSecret = "yourGameApiApplicationSecret";
    }

    public String getGameApiUrl() {
        return gameApiUrl;
    }

    public String getGameApiUserAgent() {
        return gameApiUserAgent;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getApplicationSecret() {
        return applicationSecret;
    }
}
