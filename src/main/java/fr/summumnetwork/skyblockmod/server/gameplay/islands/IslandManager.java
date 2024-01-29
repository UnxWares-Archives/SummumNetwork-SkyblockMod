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


    public IslandManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
    }

    public void init() {
        SkyblockMod.LOGGER.info("[IslandManager] Initializing IslandManager !");

    }
}
