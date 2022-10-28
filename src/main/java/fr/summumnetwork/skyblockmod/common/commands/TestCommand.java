package fr.summumnetwork.skyblockmod.common.commands;


import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.audio.radio.RadioManager;
import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.kami.modules.KamiFPSModule;
import fr.summumnetwork.skyblockmod.core.config.ModConfig;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.client.CTestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.STestPacket;
import fr.summumnetwork.skyblockmod.core.permissions.ModPermissions;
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

        CommandSource source = (CommandSource) context.getSource();
        PlayerEntity player = (PlayerEntity) source.getEntity();
        World world = player.level;

        if (!world.isClientSide) {
            SkyblockMod.LOGGER.info(args);

            switch (args.get(0)) {
                case "net":
                    ModNetwork.CHANNEL.sendToServer(new CTestPacket("Hello, client -> server"));
                    ModNetwork.CHANNEL.send(PacketDistributor.ALL.noArg(), new STestPacket("Hello server -> client"));
                    break;
                case "perms":
                    if (ModPermissions.asPlayerPermission("44add3b7-98b2-322c-a56c-abe63471e156s", "summumnetwork.farms.break")) {
                        SkyblockMod.LOGGER.info("Permission Ok!");
                    }
                    break;
                case "kami":
                    if (args.get(1).equals("fps_en")) {
                        KamiManager.enableModule(KamiFPSModule.class);
                    } else if (args.get(1).equals("fps_di")) {
                        KamiManager.disableModule(KamiFPSModule.class);
                    } else if (args.get(1).equals("set_fps_en")) {
                        KamiManager.enableSetting(KamiFPSModule.class, KamiFPSModule.Settings.BG_RED);
                    } else if (args.get(1).equals("set_fps_di")) {
                        KamiManager.disableSetting(KamiFPSModule.class, KamiFPSModule.Settings.BG_RED);
                    } else if (args.get(1).equals("save")) {
                        SkyblockMod.LOGGER.info(ModConfig.CLIENT.getKamiModules().get(KamiFPSModule.class).get());
                    }
                case "radio":
                    RadioManager.start();
                default:
                    break;
            }
        }
        args.clear();
        return 0;
    }
}


