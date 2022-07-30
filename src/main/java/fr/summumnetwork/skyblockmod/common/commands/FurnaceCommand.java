package fr.summumnetwork.skyblockmod.common.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipe;
import net.minecraft.item.crafting.IRecipeType;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.Hand;
import net.minecraft.util.datafix.fixes.FurnaceRecipes;

import java.util.Arrays;
import java.util.function.Predicate;

public class FurnaceCommand {

    public FurnaceCommand(CommandDispatcher<CommandSource> dispatcher) {
        dispatcher.register(Commands.literal("furnace").executes((command) -> {
            return furnace(command.getSource());
        }));
    }

    private int furnace(CommandSource source) throws CommandSyntaxException {
        PlayerEntity player = (PlayerEntity) source.getEntity();
        ItemStack it = null;
        ItemStack baseItem = player.getMainHandItem();

        if (!SkyblockMod.getInstance().permissionManager.asPlayerPermission(player.getStringUUID(), "summum.skyblockmod.furnace.use")) {
            MessageUtil.send(player, MessageText.HAVE_NOT_PERM);
            return 1;
        }

        for (FurnaceRecipe r : player.level.getRecipeManager().getAllRecipesFor(IRecipeType.SMELTING)) {
            ItemStack[] items = r.getIngredients().get(0).getItems();
            for (ItemStack i : items) {
                if (i.getItem() == baseItem.getItem()) {
                    it = new ItemStack(r.getResultItem().getItem(), baseItem.getCount());
                }
            }
        }
        if (it == null) { MessageUtil.send(player, MessageText.ITEM_CANNOT_BE_SMELT); return 1; }
        player.setItemInHand(Hand.MAIN_HAND, it);
        MessageUtil.send(player, MessageText.ITEM_SMELT);


        return 1;
    }
}


