package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.commands.args.MusicArgs;
import fr.summumnetwork.skyblockmod.common.commands.args.SetVoteArgs;
import fr.summumnetwork.skyblockmod.common.commands.args.VoteArgs;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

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

public class RadioCommand implements Command<CommandSource> {

    private static final RadioCommand CMD = new RadioCommand();

    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher){
        return dispatcher.register(Commands.literal("radio")
                .then(Commands.argument("arg1", StringArgumentType.string())
                        .executes(context -> {
                            args.add(StringArgumentType.getString(context, "arg1"));
                            CMD.run(context);
                            return 0;
                        })
                        .then(Commands.argument("arg2", StringArgumentType.string())
                                .executes(context -> {
                                    args.add(StringArgumentType.getString(context, "arg1"));
                                    args.add(StringArgumentType.getString(context, "arg2"));
                                    CMD.run(context);
                                    return 0;
                                })
                        )
                )
                .executes(CMD)
        );
    }

    @Override
    public int run(CommandContext<CommandSource> context) throws CommandSyntaxException {
        CommandSource source = (CommandSource) context.getSource();
        PlayerEntity player = (PlayerEntity) source.getEntity();
        World world = player.level;

        if (!world.isClientSide) {
            if (args.size() == 0) {
                MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
                MessageUtil.send(player, "§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                MessageUtil.send(player, "§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                MessageUtil.send(player, "§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                MessageUtil.send(player, "§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                MessageUtil.send(player, "§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                MessageUtil.send(player, "§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                return 0;
            }
            SkyblockMod.LOGGER.info(args);
            switch (args.get(0)) {
                case "music":
                    new MusicArgs(player, args);
                    break;
                case "vote":
                    new VoteArgs(player, args);
                    break;
                case "setvote":
                    new SetVoteArgs(player, args);
                    break;
                default:
                    MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rRadio");
                    MessageUtil.send(player, "§6/radio vote yes §7-> §rPermet d'émettre un vote positif");
                    MessageUtil.send(player, "§6/radio vote no §7-> §rPermet d'émettre un vote négatif");
                    MessageUtil.send(player, "§6/radio music list §7-> §rAffiche la liste des musiques disponibles");
                    MessageUtil.send(player, "§6/radio music on-vote §7-> §rAffiche la musique en cours de vote");
                    MessageUtil.send(player, "§6/radio music request §7-> §rAffiche la liste des musiques votées par les joueurs");
                    MessageUtil.send(player, "§6/radio setvote <id> §7-> §rPermet de lancer un vote");
                    break;
            }
        }
        args.clear();
        return 0;
    }
}
