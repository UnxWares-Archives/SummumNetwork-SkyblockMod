package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.core.utils.NativeGUIOpenUtils;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

public class EnderChestCommand extends CommandExecutor {

    public EnderChestCommand(){super("enderchest", "ec");}

    @CommandHandler(parameters = {})
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        NativeGUIOpenUtils.openEnderChest(player);
        return 0;
    }
}
