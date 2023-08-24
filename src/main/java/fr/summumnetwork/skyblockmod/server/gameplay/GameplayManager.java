package fr.summumnetwork.skyblockmod.server.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.GameApiManager;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.server.gameplay.azlink.AzlinkManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionManager;

public class GameplayManager {

    private final GameApiManager gameApiManager;
    private final AzlinkManager azlinkManager;
    private final CommandManager commandManager;
    private final DimensionManager dimensionManager;
    private final AreaManager areaManager;

    public GameplayManager() {
        this.gameApiManager = new GameApiManager();
        this.azlinkManager = new AzlinkManager();
        this.commandManager = new CommandManager();
        this.dimensionManager = new DimensionManager();
        this.areaManager = new AreaManager(this);
    }

    public void init() {
        SkyblockMod.LOGGER.info("[GameplayManager] Initializing Gameplay Modules !");

        this.gameApiManager.init(this);
        this.azlinkManager.init();
        this.commandManager.init();
        this.dimensionManager.init();
        this.areaManager.init();
    }

    public void shutdown() {
        this.azlinkManager.shutdown();
    }

    public GameApiManager getGameApiManager() {
        return gameApiManager;
    }

    public AzlinkManager getAzlinkManager() {
        return azlinkManager;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }

    public DimensionManager getDimensionManager() {
        return dimensionManager;
    }

    public AreaManager getAreaManager() {
        return areaManager;
    }
}
