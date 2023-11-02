package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.spawn;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.server.gameplay.spawn.SpawnManager;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class SpawnCommand extends CommandExecutor {

    private final SpawnManager spawnManager;
    public SpawnCommand() {
        super("spawn");
        this.spawnManager = SkyblockMod.getServerManager().getGameplayManager().getSpawnManager();
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().getPlayerOrException();

        spawnManager.teleportAtSpawn(player);

        PlayerUtils.showInformationInChat(player, ServerResponses.SPAWN_TELEPORT.getMessage());
        return 0;
    }
}
