package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp.values.WarpValues;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class WarpCommand extends CommandExecutor {
    public WarpCommand() {
        super("warp");
    }

    @CommandHandler(parameters = {CommandParameters.WARPS_LIST})
    public int handle(CommandContext<CommandSource> context, String warp) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        WarpValues.warpList = PositionsDatabase.selectFromTable("name", "warps");
        if (warp.equals("list")) {
            for (String strings : WarpValues.warpList) {
                WarpValues.warpListString = WarpValues.warpListString + strings + " ";
            }
            PlayerUtils.showInformationInChat(player, ServerResponses.WARP_LIST.getMessage() + " " + WarpValues.warpListString);
            WarpValues.warpListString = "";
            WarpValues.warpList.clear();
            return 0;
        }
        for (String strings : WarpValues.warpList) {
            if (warp.equals(strings)) {
                PlayerUtils.changeWorld(player, PositionsDatabase.selectFromWarpTablePerNameWorld("world", "warps", warp));
                player.teleportTo(player.getLevel(), PositionsDatabase.selectFromWarpTablePerName("x", "warps", warp), PositionsDatabase.selectFromWarpTablePerName("y", "warps", warp), PositionsDatabase.selectFromWarpTablePerName("z", "warps", warp), PositionsDatabase.selectFromWarpTablePerNameOrient("yaw", "warps", warp), PositionsDatabase.selectFromWarpTablePerNameOrient("pitch", "warps", warp));
                PlayerUtils.showInformationInChat(player, ServerResponses.WARP_TELEPORT.getMessage() + strings);
                WarpValues.warpListString = "";
                WarpValues.warpList.clear();
                return 0;
            }
        }
        PlayerUtils.showInformationInChat(player, ServerResponses.NO_WARP_EXIST.getMessage() + " " + warp + TextFormatting.WHITE + " n'existe pas !");
        WarpValues.warpListString = "";
        WarpValues.warpList.clear();
        return 0;
    }
}
