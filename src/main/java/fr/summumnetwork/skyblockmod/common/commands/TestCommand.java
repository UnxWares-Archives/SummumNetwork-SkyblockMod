package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

import javax.annotation.Nullable;
import java.util.Collection;

public class TestCommand extends CommandExecutor{
    public TestCommand() {
        super("test");
    }

    @CommandHandler(value = "", parameters = {CommandParameters.OPTIONAL_PLAYER}, permission = "")
    public int handle(CommandContext<CommandSource> context, @Nullable Collection<ServerPlayerEntity> optionalString) {
        System.out.println(optionalString);
        return 0;
    }
}
