package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandParameters;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class SetwarpCommand extends CommandExecutor {
    public SetwarpCommand() {
        super("setwarp");
    }

    @CommandHandler(parameters = {CommandParameters.STRING})
    public int handle(CommandContext<CommandSource> context, String newWarp) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        try {
            PositionsDatabase.insertInWarpTable("warps", newWarp, Math.round(player.getX() * 100.0) / 100.0, Math.round(player.getY() * 100.0) / 100.0, Math.round(player.getZ() * 100.0) / 100.0, player.yRot, player.xRot, player.getLevel().getServer().getWorldData().getLevelName());
            PlayerUtils.showInformationInChat(player, ServerResponses.SET_WARP.getMessage() + newWarp);
        } catch (Exception e) {
            try {
                PositionsDatabase.deleteLinesInWarpTable("warps", newWarp);
                PositionsDatabase.insertInWarpTable("warps", newWarp, Math.round(player.getX() * 100.0) / 100.0, Math.round(player.getY() * 100.0) / 100.0, Math.round(player.getZ() * 100.0) / 100.0, player.yRot, player.xRot, player.getLevel().getServer().getWorldData().getLevelName());
                PlayerUtils.showInformationInChat(player, ServerResponses.SET_WARP.getMessage() + newWarp);
            } catch (Exception exception){
                PlayerUtils.showInformationInChat(player, ServerResponses.DATABASE_INACCESSIBLE.getMessage());
            }
        }
        return 0;
    }
}
