package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.afklocations;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.server.gameplay.afklocations.AFKLocationsManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.warps.WarpsManager;
import fr.summumnetwork.skyblockmod.server.handlers.AFKEventHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AfkCommand extends CommandExecutor {

    private final AFKLocationsManager afkLocationsManager;
    public AfkCommand() {
        super("afk");
        this.afkLocationsManager = SkyblockMod.getServerManager().getGameplayManager().getAfkLocationsManager();
    }

    @CommandHandler()
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        AFKEventHandler.setTime(player, 1300);
        afkLocationsManager.teleportAtAFK(player);
        return 0;
    }

    @CommandHandler(value = "list")
    public int handleList(CommandContext<CommandSource> context) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        afkLocationsManager.list(player);
        return 0;
    }
}
