package fr.summumnetwork.skyblockmod.common.commands.impl.crate;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import fr.summumnetwork.skyblockmod.core.registries.ItemsRegistry;
import fr.summumnetwork.skyblockmod.core.enums.CrateType;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.ArrayList;

public class OldCrateCommand implements Command<CommandSource> {

    private static final OldCrateCommand CMD = new OldCrateCommand();
    private static ArrayList<String> args = new ArrayList<>();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher) {
        return dispatcher.register(Commands.literal("crate")
                .then(Commands.argument("arg1", StringArgumentType.string())
                        .executes(context -> {
                            args.add(StringArgumentType.getString(context, "arg1"));
                            CMD.run(context);
                            return 0;
                        })
                        .then(Commands.argument("arg2", StringArgumentType.string())
                                .executes(context -> {
                                    args.add(StringArgumentType.getString(context, "arg1"));
                                    args.add(StringArgumentType.getString(context, "arg2"));
                                    CMD.run(context);
                                    return 0;
                                })
                                .then(Commands.argument("arg3", StringArgumentType.string())
                                        .executes(context -> {
                                            args.add(StringArgumentType.getString(context, "arg1"));
                                            args.add(StringArgumentType.getString(context, "arg2"));
                                            args.add(StringArgumentType.getString(context, "arg3"));
                                            CMD.run(context);
                                            return 0;
                                        })
                                        .then(Commands.argument("arg4", StringArgumentType.string())
                                                .executes(context -> {
                                                    args.add(StringArgumentType.getString(context, "arg1"));
                                                    args.add(StringArgumentType.getString(context, "arg2"));
                                                    args.add(StringArgumentType.getString(context, "arg3"));
                                                    args.add(StringArgumentType.getString(context, "arg4"));
                                                    CMD.run(context);
                                                    return 0;
                                                })
                                                .then(Commands.argument("arg5", StringArgumentType.string())
                                                        .executes(context -> {
                                                            args.add(StringArgumentType.getString(context, "arg1"));
                                                            args.add(StringArgumentType.getString(context, "arg2"));
                                                            args.add(StringArgumentType.getString(context, "arg3"));
                                                            args.add(StringArgumentType.getString(context, "arg4"));
                                                            args.add(StringArgumentType.getString(context, "arg5"));
                                                            CMD.run(context);
                                                            return 0;

                                                        })
                                        )
                                )
                        )
                )
                .executes(CMD)));
    }

    @Override
    public int run(CommandContext context) throws CommandSyntaxException {

        CommandSource source = (CommandSource) context.getSource();
        PlayerEntity player = (PlayerEntity) source.getEntity();
        World world = player.level;

        if (!world.isClientSide) {
            SkyblockMod.LOGGER.info(args);

            switch (args.get(0)) {
                case "info":
                    if (args.size() == 4) {
                        try {
                            int x = Integer.parseInt(args.get(1));
                            int y = Integer.parseInt(args.get(2));
                            int z = Integer.parseInt(args.get(3));

                            BlockPos blockPos = new BlockPos(x, y, z);

                            if (world.getBlockEntity(blockPos) instanceof CrateTile) {
                                CrateTile tile = (CrateTile) world.getBlockEntity(blockPos);

                                PlayerUtils.showInformationInChat(player, "type: " + tile.getCrateType().getId());
                                PlayerUtils.showInformationInChat(player, "name: " + tile.getName());
                                PlayerUtils.showInformationInChat(player, "permission: " + tile.getPermission());
                                PlayerUtils.showInformationInChat(player, "loots: " + tile.getLoots());
                            }

                        } catch (Exception e) {
                            PlayerUtils.showInformationInChat(player, "No data");
                        }
                    }
                    break;
                case "set":
                    if (args.size() == 5) {
                        try {
                            int x = Integer.parseInt(args.get(1));
                            int y = Integer.parseInt(args.get(2));
                            int z = Integer.parseInt(args.get(3));
                            String t = args.get(4);

                            BlockPos blockPos = new BlockPos(x, y, z);

                            if (world.getBlockEntity(blockPos) instanceof CrateTile) {
                                CrateTile tile = (CrateTile) world.getBlockEntity(blockPos);

                                for (CrateType type : CrateType.values()) {
                                    if (type.getId().equals(t)) tile.setCrate(type);

                                }
                            }

                        } catch (Exception e) {
                            PlayerUtils.showInformationInChat(player, "No data");
                        }
                    }
                    break;
                case "key":
                    if (args.size() >= 2) {
                        String key = args.get(1);
                        int amount;
                        if (args.size() == 3) amount = Integer.parseInt(args.get(2));
                        else amount = 1;

                        for (CrateType type : CrateType.values()) {

                            if (type.getId().equals(key)) {
                                ItemStack stack = new ItemStack(ItemsRegistry.CRATE_KEY.get(), amount);

                                if (stack.getItem() instanceof CrateKeyItem) {
                                    CrateKeyItem item = (CrateKeyItem) stack.getItem();

                                    item.setType(type, stack);
                                    player.addItem(stack);
                                }
                            }
                        }
                    }
                default:
                    break;
            }
        }
        args.clear();
        return 0;
    }
}