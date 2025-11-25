package fr.summumnetwork.skyblockmod.server.commands.staff;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.basemod.common.utils.PlayerUtils;
import fr.summumnetwork.basemod.server.commands.CommandContext;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.Heightmap;
import net.minecraft.world.server.ServerWorld;

public class TopCommand extends CommandExecutor {

    public TopCommand() {
        super("top");
    }

    public int handle(CommandContext context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getPlayer();
        ServerWorld world = player.getLevel();
        int topPos = world.getHeight(Heightmap.Type.WORLD_SURFACE, (int) player.position().x(), (int) player.position().z());

        PlayerUtils.teleportTo(player, new BlockPos(player.position().x, topPos, player.position().z));
        return 0;
    }
}
