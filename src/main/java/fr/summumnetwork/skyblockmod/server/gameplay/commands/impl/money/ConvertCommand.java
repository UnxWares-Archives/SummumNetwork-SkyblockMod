package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.money;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.NetworkHooks;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class ConvertCommand extends CommandExecutor {
    public ConvertCommand() {
        super("convert");
    }

    @CommandHandler
    public int handle(CommandContext<CommandSource> context) {
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        NetworkHooks.openGui(player, new ConvertContainer.Provider());
        return 0;
    }
}
