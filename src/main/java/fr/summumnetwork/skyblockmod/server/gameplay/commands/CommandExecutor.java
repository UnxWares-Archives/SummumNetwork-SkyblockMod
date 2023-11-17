package fr.summumnetwork.skyblockmod.server.gameplay.commands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class CommandExecutor {

    private final String[] literals;

    public CommandExecutor(String... literals) {
        this.literals = literals;
    }

    public String[] getLiterals() {
        return literals;
    }
}
