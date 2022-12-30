package fr.summumnetwork.skyblockmod.common.commands.impl.warp;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.util.ArrayList;

public class SetwarpCommand implements Command<CommandSource> {

    private static final SetwarpCommand CMD = new SetwarpCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher){
        return dispatcher.register(Commands.literal("setwarp")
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
                MessageUtils.send(player, ServerResponses.NO_SET_WARP_SET.getMessage());
                return 0;
            }
            try {
                PositionsDatabase.insertInWarpTable("warps", String.valueOf(args.get(0)), Math.round(player.getX() * 100.0) / 100.0, Math.round(player.getY() * 100.0) / 100.0, Math.round(player.getZ() * 100.0) / 100.0);
                MessageUtils.send(player, ServerResponses.SET_WARP.getMessage() + args.get(0));
            } catch (Exception e){
                try {
                    PositionsDatabase.deleteLinesInWarpTable("warps", args.get(0));
                    PositionsDatabase.insertInWarpTable("warps", String.valueOf(args.get(0)), Math.round(player.getX() * 100.0) / 100.0, Math.round(player.getY() * 100.0) / 100.0, Math.round(player.getZ() * 100.0) / 100.0);
                    MessageUtils.send(player, ServerResponses.SET_WARP.getMessage() + args.get(0));
                } catch (Exception exception){
                    SkyblockMod.LOGGER.error("La database n'est pas accessible");
                }
            }
        }
        args.clear();
        return 0;
    }
}
