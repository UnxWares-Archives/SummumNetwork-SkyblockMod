package fr.summumnetwork.skyblockmod.server.objects;

import fr.summumnetwork.skyblockmod.server.enums.ServerFeatures;
import fr.summumnetwork.skyblockmod.server.enums.ServerType;

import java.util.List;

public class ServerProfile {

    private final String id;

    private boolean isMaintenance;
    private ServerType serverType;
    private List<ServerFeatures> enabledFeatures;

    public ServerProfile(String id, boolean isMaintenance, ServerType serverType, List<ServerFeatures> enabledFeatures) {
        this.id = id;
        this.isMaintenance = isMaintenance;
        this.serverType = serverType;
        this.enabledFeatures = enabledFeatures;
    }

    public String getId() {
        return id;
    }

    public boolean isMaintenance() {
        return isMaintenance;
    }

    public void setMaintenance(boolean maintenance) {
        isMaintenance = maintenance;
    }

    public ServerType getServerType() {
        return serverType;
    }

    public void setServerType(ServerType serverType) {
        this.serverType = serverType;
    }

    public List<ServerFeatures> getEnabledFeatures() {
        return enabledFeatures;
    }

    public void setEnabledFeatures(List<ServerFeatures> enabledFeatures) {
        this.enabledFeatures = enabledFeatures;
    }
}
