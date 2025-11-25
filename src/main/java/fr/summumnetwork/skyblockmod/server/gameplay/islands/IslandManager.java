package fr.summumnetwork.skyblockmod.server.gameplay.islands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.skyblockmod.SkyblockMod;

public class IslandManager {

    private final IslandRepository repository;
    private final IslandGridManager islandGridManager;

    public IslandManager() {
        this.repository = new IslandRepository();
        this.islandGridManager = new IslandGridManager();
    }

    public void init() {
        SkyblockMod.getInstance().getLogger().info("[IslandManager] Initializing IslandManager !");

        ServerManager.getServerSyncManager().addRepository(this.repository);
    }
}
