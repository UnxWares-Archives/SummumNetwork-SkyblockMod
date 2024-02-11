package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.World;
import net.minecraft.world.gen.Heightmap;

public class TopCommand extends CommandExecutor {

    public TopCommand() {
        super("top");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().getPlayerOrException();
        World world = player.getCommandSenderWorld();
        int topPos = world.getHeight(Heightmap.Type.WORLD_SURFACE, (int) player.position().x, (int) player.position().z);

        player.teleportTo(player.position().x, topPos, player.position().z);
        return 0;
    }
}
