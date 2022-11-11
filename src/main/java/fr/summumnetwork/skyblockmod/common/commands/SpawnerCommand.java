package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.core.init.ModBlocks;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.block.material.Material;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.data.ItemModelProvider;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.EnderChestInventory;
import net.minecraft.inventory.container.ChestContainer;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.inventory.container.SimpleNamedContainerProvider;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.datafix.fixes.SpawnerEntityTypes;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import org.lwjgl.system.CallbackI;

import java.util.ArrayList;

public class SpawnerCommand implements Command<CommandSource> {

    private static final SpawnerCommand CMD = new SpawnerCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher){
        return dispatcher.register(Commands.literal("spawner")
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
        EnderChestInventory enderChestInventory = null;

        if (!world.isClientSide) {
            if (args.size() == 0) {
                MessageUtils.send(player, MessageText.NO_GAMEMODE_SET);
                return 0;
            }
            switch (args.get(0)) {
                case "creeper":
                    player.inventory.add(1, new ItemStack(Blocks.SPAWNER.asItem()));
                    MessageUtils.send(player, MessageText.SPAWNER_GIVE + "Creeper");
                    break;
                case "skeleton": break;
                case "spider": break;
                case "giant": break;
                case "zombie": break;
                case "slime": break;
                case "ghast": break;
                case "pig_zombie": break;
                case "enderman": break;
                case "cave_spider": break;
                case "silverfish": break;
                case "blaze": break;
                case "magma_cube": break;
                case "ender_dragon": break;
                case "wither": break;
                case "bat": break;
                case "witch": break;
                case "pig": break;
                case "sheep": break;
                case "cow": break;
                case "chicken": break;
                case "squid": break;
                case "wolf": break;
                case "mooshroom": break;
                case "snowman": break;
                case "ocelot": break;
                case "iron_golem": break;
                case "horse": break;
                default:
                    MessageUtils.send(player, MessageText.NO_GAMEMODE_SET);
                    break;
            }
        }
        args.clear();
        return 0;
    }
}
