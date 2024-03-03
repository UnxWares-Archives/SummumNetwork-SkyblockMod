package fr.summumnetwork.skyblockmod.server.gameplay.islands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;

public class IslandManager {

    private final GameplayManager gameplayManager;
    private final IslandRepository repository;
    private final IslandGridManager islandGridManager;

    public IslandManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new IslandRepository();
        this.islandGridManager = new IslandGridManager();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[IslandManager] Initializing IslandManager !");

        this.gameplayManager.getServerSyncManager().addRepository(this.repository);
    }
}
