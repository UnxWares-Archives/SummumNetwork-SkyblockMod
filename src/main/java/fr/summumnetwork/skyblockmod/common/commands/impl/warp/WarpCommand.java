package fr.summumnetwork.skyblockmod.common.commands.impl.warp;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

import java.sql.SQLException;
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

public class WarpCommand implements Command<CommandSource> {

    private static final WarpCommand CMD = new WarpCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher){
        return dispatcher.register(Commands.literal("warp")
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
        ArrayList<String> warpList;
        String warpListString = "";

        if (!world.isClientSide) {
            if (args.size() == 0) {
                MessageUtils.send(player, ServerResponses.NO_WARP_SELECTED.getMessage());
                return 0;
            }
            try {
                warpList = PositionsDatabase.selectFromTable("name", "warps");
                if(args.contains("list")){
                    for(String strings : warpList){
                        warpListString=warpListString+strings+" ";
                    }
                    MessageUtils.send(player, ServerResponses.WARP_LIST.getMessage() + " " + warpListString);
                    warpList.clear();
                    args.clear();
                    return 0;
                } else {
                    for(String strings : warpList){
                        if(args.contains(strings)){
                            player.teleportTo(PositionsDatabase.selectFromWarpTablePerName("x", "warps", args.get(0)), PositionsDatabase.selectFromWarpTablePerName("y", "warps", args.get(0)), PositionsDatabase.selectFromWarpTablePerName("z", "warps", args.get(0)));
                            MessageUtils.send(player, ServerResponses.WARP_TELEPORT.getMessage() + strings);
                            warpList.clear();
                            args.clear();
                            return 0;
                        }
                    }
                }
                MessageUtils.send(player, ServerResponses.NO_WARP_EXIST.getMessage() + " " + args.get(0) + TextFormatting.WHITE + " n'existe pas !");
                warpList.clear();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        args.clear();
        return 0;
    }
}
