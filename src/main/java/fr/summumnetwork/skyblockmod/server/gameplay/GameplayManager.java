package fr.summumnetwork.skyblockmod.server.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.server.gameplay.api.GameApiManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;

public class GameplayManager {

    private final GameApiManager gameApiManager = new GameApiManager();
    private final CommandManager commandManager = new CommandManager();

    public void init() {
        this.gameApiManager.init(this);
        this.commandManager.init();
    }

    public GameApiManager getGameApiManager() {
        return gameApiManager;
    }
    public CommandManager getCommandManager() {
        return commandManager;
    }
}
