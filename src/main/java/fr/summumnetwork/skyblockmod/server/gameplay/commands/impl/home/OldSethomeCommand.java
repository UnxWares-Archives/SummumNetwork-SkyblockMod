package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.home;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

import java.util.ArrayList;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class OldSethomeCommand implements Command<CommandSource> {

    private static final OldSethomeCommand CMD = new OldSethomeCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher) {
        return dispatcher.register(Commands.literal("sethome")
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
        World world = player.getEntityWorld();

        if (!world.isRemote()) {
            if (args.size() == 0) {

                return 0;
            }
            try {
               PlayerUtils.showInformationInChat(player, ServerResponses.SET_HOME.getMessage() + args.get(0));
            } catch (Exception e){
                try {
                   PlayerUtils.showInformationInChat(player, ServerResponses.SET_HOME.getMessage() + args.get(0));
                } catch (Exception exception){
                    SkyblockMod.LOGGER.error("La database n'est pas accessible");
                }
            }
        }
        args.clear();
        return 0;
    }
}
