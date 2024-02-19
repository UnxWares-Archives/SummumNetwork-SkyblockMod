package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipe;
import net.minecraft.item.crafting.IRecipeType;
import net.minecraft.util.Hand;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class FurnaceCommand extends CommandExecutor {
    public FurnaceCommand() {
        super("furnace");
    }

    @CommandHandler()
    public int handle(CommandContext<CommandSource> context) throws CommandSyntaxException {
        ServerPlayerEntity player = context.getSource().asPlayer();
        ItemStack it = null;
        ItemStack baseItem = player.getActiveItemStack();

        for (FurnaceRecipe r : player.getServerWorld().getRecipeManager().getRecipesForType(IRecipeType.SMELTING)) {
            ItemStack[] items = r.getIngredients().get(0).getMatchingStacks();
            for (ItemStack i : items) {
                if (i.getItem() == baseItem.getItem()) {
                    it = new ItemStack(r.getRecipeOutput().getItem(), baseItem.getCount());
                }
            }
        }
        if (it == null) { PlayerUtils.showInformationInChat(player, ServerResponses.ITEM_CANNOT_BE_SMELT.getMessage()); return 1; }
        player.setHeldItem(player.getActiveHand(), it);
        PlayerUtils.showInformationInChat(player, ServerResponses.ITEM_SMELT.getMessage());

        return 0;
    }
}
