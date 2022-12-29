package fr.summumnetwork.skyblockmod.common.commands.impl.utilities;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.LiteralCommandNode;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipe;
import net.minecraft.item.crafting.IRecipeType;
import net.minecraft.util.Hand;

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

public class OldFurnaceCommand implements Command<CommandSource> {

    private static final OldFurnaceCommand CMD = new OldFurnaceCommand();

    public static LiteralCommandNode<CommandSource> register(CommandDispatcher<CommandSource> dispatcher) {
        return dispatcher.register(Commands.literal("furnace")
                .executes(CMD));
    }

    @Override
    public int run(CommandContext<CommandSource> context) throws CommandSyntaxException {
        CommandSource source = (CommandSource) context.getSource();
        PlayerEntity player = (PlayerEntity) source.getEntity();
        ItemStack it = null;
        ItemStack baseItem = player.getMainHandItem();

        for (FurnaceRecipe r : player.level.getRecipeManager().getAllRecipesFor(IRecipeType.SMELTING)) {
            ItemStack[] items = r.getIngredients().get(0).getItems();
            for (ItemStack i : items) {
                if (i.getItem() == baseItem.getItem()) {
                    it = new ItemStack(r.getResultItem().getItem(), baseItem.getCount());
                }
            }
        }
        if (it == null) { MessageUtils.send(player, MessageText.ITEM_CANNOT_BE_SMELT); return 1; }
        player.setItemInHand(Hand.MAIN_HAND, it);
        MessageUtils.send(player, MessageText.ITEM_SMELT);


        return 0;
    }
}


