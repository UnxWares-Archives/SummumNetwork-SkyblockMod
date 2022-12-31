package fr.summumnetwork.skyblockmod.common.commands.impl.radio.player;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.server.SPlayerPacket;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.NetworkHooks;
import net.minecraftforge.fml.network.PacketDistributor;

public class PlayerCommand extends CommandExecutor {

    public PlayerCommand() {super("player");}

    @CommandHandler
    public int handle(CommandContext<CommandSource> context){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SPlayerPacket());
        return 0;
    }
}
