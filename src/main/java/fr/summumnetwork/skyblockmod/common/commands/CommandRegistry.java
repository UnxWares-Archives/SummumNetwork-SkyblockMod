package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;

import java.util.ArrayList;

public class CommandRegistry {
    private final ArrayList<CommandExecutor> COMMANDS = Lists.newArrayList();

    private final CommandExecutor TEST = register(new TestCommand());

    private CommandExecutor register(CommandExecutor command) {
        COMMANDS.add(command);
        return command;
    }

    public ArrayList<CommandExecutor> getCommands() {
        return COMMANDS;
    }
}
