package fr.summumnetwork.skyblockmod.server.config;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionInfo;

import java.util.List;

public class ServerConfig {

    private final String gameApiUrl;
    private final String gameApiUserAgent;
    private final String applicationId;
    private final String applicationSecret;
    private final List<DimensionInfo> dimensions;

    public ServerConfig() {
        this.gameApiUrl = "http://apiHost/";
        this.gameApiUserAgent = "UserAgent";
        this.applicationId = "yourGameApiApplicationID";
        this.applicationSecret = "yourGameApiApplicationSecret";
        this.dimensions = Lists.newArrayList(new DimensionInfo());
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

    public List<DimensionInfo> getDimensions() {
        return dimensions;
    }
}
