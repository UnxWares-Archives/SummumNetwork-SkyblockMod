package fr.summumnetwork.skyblockmod.common.commands.impl.utilities;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameType;
import net.minecraft.world.World;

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
                MessageUtils.send(player, ServerResponses.NO_GAMEMODE_SET.getMessage());
                return 0;
            }
            switch (args.get(0)) {
                case "0":
                    player.setGameMode(GameType.SURVIVAL);
                    MessageUtils.send(player, ServerResponses.SET_GAMEMODE.getMessage() + "Survie");
                    break;
                case "1":
                    player.setGameMode(GameType.CREATIVE);
                    MessageUtils.send(player, ServerResponses.SET_GAMEMODE.getMessage() + "Créatif");
                    break;
                case "2":
                    player.setGameMode(GameType.ADVENTURE);
                    MessageUtils.send(player, ServerResponses.SET_GAMEMODE.getMessage() + "Aventure");
                    break;
                case "3":
                    player.setGameMode(GameType.SPECTATOR);
                    MessageUtils.send(player, ServerResponses.SET_GAMEMODE.getMessage() + "Spectateur");
                    break;
                default:
                    MessageUtils.send(player, ServerResponses.NO_GAMEMODE_SET.getMessage());
                    break;
            }
        }
        args.clear();
        return 0;
    }
}
