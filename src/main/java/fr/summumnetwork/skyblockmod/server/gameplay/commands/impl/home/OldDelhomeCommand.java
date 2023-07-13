package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.home;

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

import java.util.ArrayList;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class OldDelhomeCommand implements Command<CommandSource> {

    private static final OldDelhomeCommand CMD = new OldDelhomeCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher) {
        return dispatcher.register(Commands.literal("delhome")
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

                return 0;
            }
            try {
                PositionsDatabase.deleteLinesInHomeTable("homes", player.getName().getString(), args.get(0));
                PlayerUtils.showInformationInChat(player, ServerResponses.NO_HOME_EXIST.getMessage() + args.get(0) + TextFormatting.WHITE + " a bien été supprimé !");
            } catch (Exception e){
                PlayerUtils.showInformationInChat(player, ServerResponses.NO_HOME_EXIST.getMessage() + " " + args.get(0) + TextFormatting.WHITE + " n'existe pas !");
            }
        }
        args.clear();
        return 0;
    }
}
