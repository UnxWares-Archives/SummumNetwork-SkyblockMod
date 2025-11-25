package fr.summumnetwork.skyblockmod.server.commands.dimension;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.common.utils.PlayerUtils;
import fr.summumnetwork.basemod.server.commands.CommandContext;
import fr.summumnetwork.basemod.server.commands.CommandExecutor;
import fr.summumnetwork.basemod.server.dimensions.DimensionManager;
import fr.summumnetwork.skyblockmod.server.ServerProxy;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.server.ServerWorld;

public class DimTpCommand extends CommandExecutor {

    private final DimensionManager dimensionManager = ServerManager.getDimensionManager();

    public DimTpCommand() {
        super("dimTp");
    }

    public int handle(CommandContext context, String dimensionId) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getPlayer();
        ServerWorld destWorld = dimensionId.equalsIgnoreCase("overworld") ? ServerProxy.getServer().overworld() : this.dimensionManager.getWorldByName(dimensionId);

        if (destWorld == null) {
            PlayerUtils.sendChatMessage(player, "Failed to find dimension: " + dimensionId);
            return 1;
        }

        this.dimensionManager.changeDimension(player, destWorld);
        return 0;
    }
}
