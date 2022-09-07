package fr.summumnetwork.skyblockmod.common.commands;


import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.client.CTestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.STestPacket;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.PacketDistributor;

import java.util.ArrayList;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class TestCommand implements Command<CommandSource> {

    private static final TestCommand CMD = new TestCommand();
    private static ArrayList<String> args = new ArrayList<>();
    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher) {
        return dispatcher.register(Commands.literal("test")
                .then(Commands.argument("arg1", StringArgumentType.string())
                        .executes(context -> {
                            args.add(StringArgumentType.getString(context, "arg1"));
                            CMD.run(context);
                            return 0;
                        } )
                        .then(Commands.argument("arg2", StringArgumentType.string())
                                .executes(context -> {
                                    args.add(StringArgumentType.getString(context, "arg1"));
                                    args.add(StringArgumentType.getString(context, "arg2"));
                                    CMD.run(context);
                                    return 0;
                                })
                        )
                )
                .executes(CMD));
    }

    @Override
    public int run(CommandContext context) throws CommandSyntaxException {
        SkyblockMod.LOGGER.info("TEST smeh");

        CommandSource source = (CommandSource) context.getSource();
        PlayerEntity player = (PlayerEntity) source.getEntity();
        World world = player.level;

        if (!world.isClientSide) {

            switch (args.get(0)) {
                case "net":
                    ModNetwork.CHANNEL.sendToServer(new CTestPacket("Hello, client -> server"));
                    ModNetwork.CHANNEL.send(PacketDistributor.ALL.noArg(), new STestPacket("Hello server -> client"));
                    break;
                default:
                    break;
            }
        }
        args.clear();
        return 0;
    }
}


