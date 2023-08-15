package fr.summumnetwork.skyblockmod.server.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.GameApiManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionManager;

public class GameplayManager {

    private final GameApiManager gameApiManager = new GameApiManager();
    private final CommandManager commandManager = new CommandManager();
    private final DimensionManager dimensionManager = new DimensionManager();

    public void init() {
        SkyblockMod.LOGGER.info("[GameplayManager] Initializing Gameplay Modules !");

        this.gameApiManager.init(this);
        this.commandManager.init();
        this.dimensionManager.init();
    }

    public GameApiManager getGameApiManager() {
        return gameApiManager;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }

    public DimensionManager getDimensionManager() {
        return dimensionManager;
    }
}
