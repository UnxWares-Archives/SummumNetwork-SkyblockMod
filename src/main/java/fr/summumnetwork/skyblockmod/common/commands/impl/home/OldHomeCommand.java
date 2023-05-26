package fr.summumnetwork.skyblockmod.common.commands.impl.home;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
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

public class OldHomeCommand implements Command<CommandSource> {

    private static final OldHomeCommand CMD = new OldHomeCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher){
        return dispatcher.register(Commands.literal("home")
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
        ArrayList<String> homeList;
        String homeListString = "";

        if (!world.isClientSide) {
            if (args.size() == 0) {
                PlayerUtils.showInformationInChat(player, ServerResponses.NO_HOME_SELECTED.getMessage());
                return 0;
            }
            try {
                homeList = PositionsDatabase.selectFromHomeTablePerPseudo("name", "homes", player.getName().getString());
                if(args.contains("list")){
                    for(String strings : homeList){
                        homeListString=homeListString+strings+" ";
                    }
                    PlayerUtils.showInformationInChat(player, ServerResponses.HOME_LIST.getMessage() + " " + homeListString);
                    homeList.clear();
                    args.clear();
                    return 0;
                } else {
                    for(String strings : homeList){
                        if(args.contains(strings)){
                            player.teleportTo(PositionsDatabase.selectFromHomeTablePerNameAndPseudo("x", "homes", args.get(0), player.getName().getString()), PositionsDatabase.selectFromHomeTablePerNameAndPseudo("y", "homes", args.get(0), player.getName().getString()), PositionsDatabase.selectFromHomeTablePerNameAndPseudo("z", "homes", args.get(0), player.getName().getString()));
                            PlayerUtils.showInformationInChat(player, ServerResponses.HOME_TELEPORT.getMessage() + strings);
                            homeList.clear();
                            args.clear();
                            return 0;
                        }
                    }
                }
                PlayerUtils.showInformationInChat(player, ServerResponses.NO_HOME_EXIST.getMessage() + args.get(0) + TextFormatting.WHITE + " n'existe pas !");
                homeList.clear();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        args.clear();
        return 0;
    }
}
