package fr.summumnetwork.skyblockmod.server.config;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.server.enums.ServerFeatures;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionInfo;

import java.util.List;

public class ServerConfig {

    private final String gameApiUrl;
    private final String gameApiUserAgent;
    private final String azUrl;
    private final String azKey;
    private final int azlinkPort;
    private final String applicationId;
    private final String applicationSecret;
    private final List<ServerFeatures> features;
    private final List<DimensionInfo> dimensions;

    public ServerConfig() {
        this.gameApiUrl = "http://apiHost/";
        this.gameApiUserAgent = "UserAgent";
        this.azUrl = "http://azuriom/";
        this.azKey = "azKey";
        this.azlinkPort = 0;
        this.applicationId = "yourGameApiApplicationID";
        this.applicationSecret = "yourGameApiApplicationSecret";
        this.features = Lists.newArrayList(ServerFeatures.values());
        this.dimensions = Lists.newArrayList(new DimensionInfo());
    }

    public String getGameApiUrl() {
        return gameApiUrl;
    }

    public String getGameApiUserAgent() {
        return gameApiUserAgent;
    }

    public String getAzUrl() {
        return azUrl;
    }

    public String getAzKey() {
        return azKey;
    }

    public int getAzlinkPort() {
        return azlinkPort;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getApplicationSecret() {
        return applicationSecret;
    }

    public List<ServerFeatures> getFeatures() {
        return features;
    }

    public List<DimensionInfo> getDimensions() {
        return dimensions;
    }
}
