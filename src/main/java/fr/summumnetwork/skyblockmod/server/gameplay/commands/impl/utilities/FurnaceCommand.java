package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandEntry;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandHandler;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipe;
import net.minecraft.item.crafting.IRecipeType;
import net.minecraft.util.Hand;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@CommandEntry()
public class FurnaceCommand extends CommandExecutor {
    public FurnaceCommand() {
        super("furnace");
    }

    @CommandHandler()
    public int handle(CommandContext<CommandSource> context) {
        PlayerEntity player = (PlayerEntity) context.getSource().getEntity();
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
        if (it == null) { PlayerUtils.showInformationInChat(player, ServerResponses.ITEM_CANNOT_BE_SMELT.getMessage()); return 1; }
        player.setItemInHand(Hand.MAIN_HAND, it);
        PlayerUtils.showInformationInChat(player, ServerResponses.ITEM_SMELT.getMessage());

        return 0;
    }
}
