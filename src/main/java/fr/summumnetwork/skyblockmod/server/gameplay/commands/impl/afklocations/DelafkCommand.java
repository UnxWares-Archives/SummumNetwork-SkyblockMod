package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.afklocations;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.arguments.IntegerArgumentType;
import fr.summumnetwork.skyblockmod.common.arguments.StringArgumentType;
import fr.summumnetwork.skyblockmod.server.gameplay.afklocations.AFKLocationsManager;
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

public class DelafkCommand extends CommandExecutor {

    private final AFKLocationsManager afkLocationsManager;
    public DelafkCommand() {
        super("delafk");
        this.afkLocationsManager = SkyblockMod.getServerManager().getGameplayManager().getAfkLocationsManager();
    }

    @CommandHandler(parameters = {IntegerArgumentType.class})
    public int handle(CommandContext<CommandSource> context, Integer AFKLocation) throws CommandSyntaxException {
        final ServerPlayerEntity player = context.getSource().getPlayerOrException();
        afkLocationsManager.delAFKLocation(player, AFKLocation);
        return 0;
    }
}
