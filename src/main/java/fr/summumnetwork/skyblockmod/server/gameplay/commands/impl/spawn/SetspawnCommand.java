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
public class SetspawnCommand extends CommandExecutor {
    public SetspawnCommand() {
        super("setspawn");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        try {
            PositionsDatabase.deleteLinesInSpawnTable("spawn");
            PositionsDatabase.insertInSpawnTable("spawn", Math.round(player.getX() * 100.0) / 100.0, Math.round(player.getY() * 100.0) / 100.0, Math.round(player.getZ() * 100.0) / 100.0, player.yRot, player.xRot, player.getLevel().getServer().getWorldData().getLevelName());
            PlayerUtils.showInformationInChat(player, ServerResponses.SPAWN_SET.getMessage());
        } catch (Exception e){
            PlayerUtils.showInformationInChat(player, ServerResponses.DATABASE_INACCESSIBLE.getMessage());
        }
        return 0;
    }
}
