package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.warp;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.warps.WarpsManager;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class WarpCommand extends CommandExecutor {

    private final WarpsManager warpsManager;

    public WarpCommand() {
        super("warp");
        this.warpsManager = SkyblockMod.getServerManager().getGameplayManager().getWarpsManager();
    }

    @CommandHandler(parameters = {StringArgumentType.class})
    public int handle(CommandContext<CommandSource> context, String warp) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        warpsManager.teleportAtWarp(player, warp);
        return 0;
    }
}
