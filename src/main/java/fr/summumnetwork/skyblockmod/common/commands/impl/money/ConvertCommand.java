package fr.summumnetwork.skyblockmod.common.commands.impl.money;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.NetworkHooks;

public class ConvertCommand {

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher) {
        return dispatcher.register(
            Commands.literal("convert")
                .requires(source -> source.getEntity() instanceof ServerPlayerEntity)
                .executes(context -> {
                    ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
                    NetworkHooks.openGui(player, new ConvertContainer.Provider());
                    return 0;
                })
        );
    }
}
