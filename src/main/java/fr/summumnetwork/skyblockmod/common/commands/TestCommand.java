package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.ServerPlayerEntity;

public class TestCommand extends CommandExecutor {

    public TestCommand() {
        super("test");
    }

    @CommandHandler(value = "", parameters = { CommandParameters.STRING, CommandParameters.FLOAT, CommandParameters.PLAYER}, permission = "")
    public int handle(CommandContext<CommandSource> source, String arg1, float arg2, ServerPlayerEntity arg3) {
        System.out.println("EXECUTION..... " + source);
        System.out.println(arg1);
        System.out.println(arg2);
        System.out.println(arg3);
        return 0;
    }
}
