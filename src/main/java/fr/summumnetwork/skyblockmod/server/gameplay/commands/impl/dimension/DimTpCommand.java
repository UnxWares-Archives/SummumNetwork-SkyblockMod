package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.dimension;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionManager;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.server.ServerWorld;

public class DimTpCommand extends CommandExecutor {

    private final DimensionManager dimensionManager = SkyblockMod.getServerManager().getGameplayManager().getDimensionManager();

    public DimTpCommand() {
        super("dimTp");
    }

    @CommandHandler(parameters = {CommandParameters.STRING})
    public int handle(CommandContext<CommandSource> context, String dimensionId) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().getPlayerOrException();
        ServerWorld destWorld = dimensionId.equalsIgnoreCase("spawn") ? ServerManager.getServer().overworld() : this.dimensionManager.getWorldByName(dimensionId);

        if (destWorld == null) {
            PlayerUtils.showInformationInChat(player, "Failed to find dimension: " + dimensionId);
            return 1;
        }

        this.dimensionManager.changeDimension(player, destWorld);
        return 0;
    }
}
