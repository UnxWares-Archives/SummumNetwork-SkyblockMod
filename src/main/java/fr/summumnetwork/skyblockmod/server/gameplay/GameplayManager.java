package fr.summumnetwork.skyblockmod.server.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;

public class GameplayManager {

    private final CommandManager commandManager = new CommandManager();

    public void init() {
        this.commandManager.init();
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }
}
