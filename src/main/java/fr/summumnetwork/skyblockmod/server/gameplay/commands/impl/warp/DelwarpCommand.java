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
import net.minecraft.util.text.TextFormatting;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class DelwarpCommand extends CommandExecutor {
    public DelwarpCommand() {
        super("delwarp");
    }

    @CommandHandler(parameters = {CommandParameters.WARPS})
    public int handle(CommandContext<CommandSource> context, String warp) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        try {
            PositionsDatabase.deleteLinesInWarpTable("warps", warp);
            PlayerUtils.showInformationInChat(player, ServerResponses.NO_WARP_EXIST.getMessage() + " " + warp + TextFormatting.WHITE + " a bien été supprimé !");
        } catch (Exception e) {
            PlayerUtils.showInformationInChat(player, ServerResponses.NO_WARP_EXIST.getMessage() + " " + warp + TextFormatting.WHITE + " n'existe pas !");
        }
        return 0;
    }
}
