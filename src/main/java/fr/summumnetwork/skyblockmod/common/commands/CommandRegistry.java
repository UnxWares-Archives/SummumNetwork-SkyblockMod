package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.FurnaceCommand;

import java.util.ArrayList;

public class CommandRegistry {
    private final ArrayList<CommandExecutor> COMMANDS = Lists.newArrayList();

    private final CommandExecutor FURNACE = register(new FurnaceCommand());

    private CommandExecutor register(CommandExecutor command) {
        COMMANDS.add(command);
        return command;
    }

    public ArrayList<CommandExecutor> getCommands() {
        return COMMANDS;
    }
}
