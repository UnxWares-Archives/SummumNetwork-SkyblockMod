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
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.server.STestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.radio.RadioVotePacket;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.PacketDistributor;

import java.util.ArrayList;
import java.util.function.Supplier;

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
    public ArrayList<PlayerEntity> votePerPlayer = new ArrayList<>();
    public boolean votesAreOpen = false;
    public String musicTitle = " ";
    public Integer musicId = 0;
    public Integer numberOfGoodVotes = 0;
    public Integer numberOfBadVotes = 0;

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
                ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> (ServerPlayerEntity) player), new RadioVotePacket("Music"));
                return 0;
            }
            SkyblockMod.LOGGER.info(args);
            switch (args.get(0)) {
                case "music":
                    new MusicArgs(player, args, world);
                    break;
                case "vote":
                    new VoteArgs(player, args, votePerPlayer, votesAreOpen, numberOfGoodVotes, numberOfBadVotes);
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
