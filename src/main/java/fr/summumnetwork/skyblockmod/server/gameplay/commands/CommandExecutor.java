package fr.summumnetwork.skyblockmod.server.gameplay.commands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class CommandExecutor {

    private final String name;

    public CommandExecutor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
