package fr.summumnetwork.skyblockmod.common.commands.impl.spawn;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

public class SpawnCommand extends CommandExecutor {
    public SpawnCommand() {super("spawn");}

    @CommandHandler
    public int handle(CommandContext<CommandSource> context){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        PlayerUtils.changeWorld(player, PositionsDatabase.selectFromSpawnTableWorld("world", "spawn"));
        player.teleportTo(player.getLevel(), PositionsDatabase.selectFromSpawnTable("x", "spawn"), PositionsDatabase.selectFromSpawnTable("y", "spawn"), PositionsDatabase.selectFromSpawnTable("z", "spawn"), PositionsDatabase.selectFromSpawnTableOrient("yaw", "spawn"), PositionsDatabase.selectFromSpawnTableOrient("pitch", "spawn"));
        PlayerUtils.showInformationInChat(player, ServerResponses.SPAWN_TELEPORT.getMessage());
        return 0;
    }
}
