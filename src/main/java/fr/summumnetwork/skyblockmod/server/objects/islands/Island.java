package fr.summumnetwork.skyblockmod.server.objects.islands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class Island {

    private String id;
    private int index;
    private IslandTeam team;
    private String serverId;
    private IslandArea area;
    private int width;
    private int islandLevel;
    private float islandXp;
    private int boundsLimitUpgradeLevel;

    public Island(String id, IslandTeam team) {
        this.id = id;
        this.team = team;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
