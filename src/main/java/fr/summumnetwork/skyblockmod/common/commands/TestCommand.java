package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.command.CommandSource;

public class TestCommand extends CommandExecutor {

    public TestCommand() {
        super("test");
    }

    @CommandHandler(value = "", parameters = { CommandParameters.STRING, CommandParameters.STRING, CommandParameters.STRING, CommandParameters.STRING }, permission = "")
    public int handle(CommandContext<CommandSource> source) {
        System.out.println("EXECUTION..... " + source);
        return 0;
    }
}
