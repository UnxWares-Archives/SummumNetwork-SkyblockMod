package fr.summumnetwork.skyblockmod.server.objects;

public class ServerProfile {

    private final String id;

    private boolean isMaintenance;

    public ServerProfile(String id, boolean isMaintenance) {
        this.id = id;
        this.isMaintenance = isMaintenance;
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
}
