package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.server.commands.database.WarpDatabase;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameType;
import net.minecraft.world.World;

import java.io.Console;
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
                MessageUtils.send(player, MessageText.NO_SET_WARP_SET);
                return 0;
            }
            System.out.println("Marche" + Math.round(player.getX()*100.0)/100.0 + "\n" + Math.round(player.getY()*100.0)/100.0 + "\n" + Math.round(player.getZ()*100.0)/100.0);
            WarpDatabase.insertInTable("warps", String.valueOf(args.get(0)), Math.round(player.getX()*100.0)/100.0,Math.round(player.getY()*100.0)/100.0,Math.round(player.getZ()*100.0)/100.0);
            System.out.println("Pas");
        }
        args.clear();
        return 0;
    }
}
