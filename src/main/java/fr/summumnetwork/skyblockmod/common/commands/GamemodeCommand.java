package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.common.commands.radio.args.MusicArgs;
import fr.summumnetwork.skyblockmod.common.commands.radio.args.SetVoteArgs;
import fr.summumnetwork.skyblockmod.common.commands.radio.args.VoteArgs;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.server.radio.SRadioVotePacket;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.PacketDistributor;

import java.util.ArrayList;

public class GamemodeCommand implements Command<CommandSource> {

    private static final GamemodeCommand CMD = new GamemodeCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher){
        return dispatcher.register(Commands.literal("gm")
                .then(Commands.argument("arg1", StringArgumentType.string())
                        .executes(context -> {
                            args.add(StringArgumentType.getString(context, "arg1"));
                            CMD.run(context);
                            return 0;
                        })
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
                MessageUtils.send(player, MessageText.NO_GAMEMODE_SET);
                return 0;
            }
            switch (args.get(0)) {
                case "0":
                    player.setGameMode(GameType.SURVIVAL);
                    MessageUtils.send(player, MessageText.SET_GAMEMODE + "Survie");
                    break;
                case "1":
                    player.setGameMode(GameType.CREATIVE);
                    MessageUtils.send(player, MessageText.SET_GAMEMODE + "Créatif");
                    break;
                case "2":
                    player.setGameMode(GameType.ADVENTURE);
                    MessageUtils.send(player, MessageText.SET_GAMEMODE + "Aventure");
                    break;
                case "3":
                    player.setGameMode(GameType.SPECTATOR);
                    MessageUtils.send(player, MessageText.SET_GAMEMODE + "Spectateur");
                    break;
                default:
                    MessageUtils.send(player, MessageText.NO_GAMEMODE_SET);
                    break;
            }
        }
        args.clear();
        return 0;
    }
}
