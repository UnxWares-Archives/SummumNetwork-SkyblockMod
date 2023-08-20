package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.util.List;

public class AzlinkServerData {

    private final AzlinkPlatformData platform;
    private final String version;

    private final List<AzlinkPlayerData> players;
    private final int maxPlayers;

    private final AzlinkSystemData system;
    private final AzlinkWorldData worlds;

    private final boolean full;

    public AzlinkServerData(AzlinkPlatformData platform, String version, List<AzlinkPlayerData> players,
                            int maxPlayers, AzlinkSystemData system, AzlinkWorldData worlds, boolean full) {
        this.platform = platform;
        this.version = version;
        this.players = players;
        this.maxPlayers = maxPlayers;
        this.system = system;
        this.worlds = worlds;
        this.full = full;
    }

    public AzlinkPlatformData getPlatform() {
        return this.platform;
    }

    public String getVersion() {
        return this.version;
    }

    public List<AzlinkPlayerData> getPlayers() {
        return this.players;
    }

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public AzlinkSystemData getSystem() {
        return this.system;
    }

    public AzlinkWorldData getWorlds() {
        return this.worlds;
    }

    public boolean isFull() {
        return this.full;
    }
}
