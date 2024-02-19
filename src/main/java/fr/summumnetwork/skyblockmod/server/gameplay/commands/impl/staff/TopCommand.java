package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.staff;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.Heightmap;
import net.minecraft.world.server.ServerWorld;

public class TopCommand extends CommandExecutor {

    public TopCommand() {
        super("top");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().asPlayer();
        ServerWorld world = player.getServerWorld();
        int topPos = world.getHeight(Heightmap.Type.WORLD_SURFACE, (int) player.getPositionVec().getX(), (int) player.getPositionVec().getZ());

        PlayerUtils.teleportTo(player, new BlockPos(player.getPositionVec().x, topPos, player.getPositionVec().z));
        return 0;
    }
}
