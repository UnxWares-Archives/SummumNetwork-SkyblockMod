package fr.summumnetwork.skyblockmod.common.commands.impl.radio.player;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.core.network.NetworkRegistry;
import fr.summumnetwork.skyblockmod.core.network.server.SPlayerPacket;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.PacketDistributor;

public class PlayerCommand extends CommandExecutor {

    public PlayerCommand() {super("player");}

    @CommandHandler
    public int handle(CommandContext<CommandSource> context){
        ServerPlayerEntity player = (ServerPlayerEntity) context.getSource().getEntity();
        NetworkRegistry.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SPlayerPacket());
        return 0;
    }
}
