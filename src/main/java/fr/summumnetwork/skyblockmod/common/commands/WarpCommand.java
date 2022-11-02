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
import fr.summumnetwork.skyblockmod.server.commands.database.WarpDatabase;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.network.PacketDistributor;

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
                MessageUtils.send(player, MessageText.NO_WARP_SELECTED);
                return 0;
            }
            try {
                warpList = WarpDatabase.selectFromTable("name", "warps");
                if(args.contains("list")){
                    for(String strings : warpList){
                        warpListString=warpListString+strings+" ";
                    }
                    MessageUtils.send(player, MessageText.WARP_LIST + " " + warpListString);
                    args.clear();
                    return 0;
                } else {
                    for(String strings : warpList){
                        if(args.contains(strings)){
                            player.teleportTo(WarpDatabase.selectFromTablePerName("x", "warps", args.get(0)),WarpDatabase.selectFromTablePerName("y", "warps", args.get(0)),WarpDatabase.selectFromTablePerName("z", "warps", args.get(0)));
                            MessageUtils.send(player, MessageText.WARP_TELEPORT + strings);
                            args.clear();
                            return 0;
                        }
                    }
                }
                MessageUtils.send(player, MessageText.NO_WARP_EXIST + " " + args.get(0) + TextFormatting.WHITE + " n'existe pas !");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        args.clear();
        return 0;
    }
}
