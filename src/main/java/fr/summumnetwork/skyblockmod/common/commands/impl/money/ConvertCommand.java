package fr.summumnetwork.skyblockmod.common.commands.impl.money;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.NetworkHooks;

public class ConvertCommand extends CommandExecutor {
    public ConvertCommand() {super("convert");}

    @CommandHandler
    public int handle(CommandContext<CommandSource> context){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        NetworkHooks.openGui(player, new ConvertContainer.Provider());
        return 0;
    }
}
