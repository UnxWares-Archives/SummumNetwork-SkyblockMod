package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.spawn;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class SpawnCommand extends CommandExecutor {
    public SpawnCommand() {
        super("spawn");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        PlayerUtils.changeWorld(player, PositionsDatabase.selectFromSpawnTableWorld("world", "spawn"));
        player.teleportTo(player.getLevel(), PositionsDatabase.selectFromSpawnTable("x", "spawn"), PositionsDatabase.selectFromSpawnTable("y", "spawn"), PositionsDatabase.selectFromSpawnTable("z", "spawn"), PositionsDatabase.selectFromSpawnTableOrient("yaw", "spawn"), PositionsDatabase.selectFromSpawnTableOrient("pitch", "spawn"));
        PlayerUtils.showInformationInChat(player, ServerResponses.SPAWN_TELEPORT.getMessage());
        return 0;
    }
}
