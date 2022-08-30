package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.client.CTestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.STestPacket;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraftforge.fml.network.PacketDistributor;

public class TestCommand {

    public TestCommand(CommandDispatcher<CommandSource> dispatcher) {
        dispatcher.register(Commands.literal("test").executes((command) -> {
            return test(command.getSource());
        }));
    }

    private int test(CommandSource source) throws CommandSyntaxException {

        ModNetwork.CHANNEL.sendToServer(new CTestPacket("Hello, from server"));
        ModNetwork.CHANNEL.send(PacketDistributor.ALL.noArg(), new STestPacket("Hello, from client"));


        return 1;
    }
}


