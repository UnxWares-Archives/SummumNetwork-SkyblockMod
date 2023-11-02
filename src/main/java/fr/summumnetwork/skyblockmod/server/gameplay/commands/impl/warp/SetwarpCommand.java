package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class SetwarpCommand extends CommandExecutor {
    public SetwarpCommand() {
        super("setwarp");
    }

    @CommandHandler(parameters = {StringArgumentType.class})
    public int handle(CommandContext<CommandSource> context, String newWarp) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        try {
            PlayerUtils.showInformationInChat(player, ServerResponses.SET_WARP.getMessage() + newWarp);
        } catch (Exception e) {
            try {
                PlayerUtils.showInformationInChat(player, ServerResponses.SET_WARP.getMessage() + newWarp);
            } catch (Exception exception){
                PlayerUtils.showInformationInChat(player, ServerResponses.DATABASE_INACCESSIBLE.getMessage());
            }
        }
        return 0;
    }
}
