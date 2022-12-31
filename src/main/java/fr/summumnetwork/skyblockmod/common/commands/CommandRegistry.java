package fr.summumnetwork.skyblockmod.common.commands;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.common.commands.impl.crate.CrateCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.RadioCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.radio.player.PlayerCommand;
import fr.summumnetwork.skyblockmod.common.commands.impl.utilities.FurnaceCommand;

import java.util.ArrayList;

public class CommandRegistry {
    private final ArrayList<CommandExecutor> COMMANDS = Lists.newArrayList();

    private final CommandExecutor FURNACE = register(new FurnaceCommand());
    private final CommandExecutor CRATE = register(new CrateCommand());
    private final CommandExecutor RADIO = register(new RadioCommand());
    private final CommandExecutor PLAYER = register(new PlayerCommand());

    private CommandExecutor register(CommandExecutor command) {
        COMMANDS.add(command);
        return command;
    }

    public ArrayList<CommandExecutor> getCommands() {
        return COMMANDS;
    }
}
