package fr.summumnetwork.skyblockmod.common.commands.impl.utilities;

import com.mojang.brigadier.context.CommandContext;
import fr.summumnetwork.skyblockmod.common.commands.CommandExecutor;
import fr.summumnetwork.skyblockmod.common.commands.CommandHandler;
import fr.summumnetwork.skyblockmod.common.commands.CommandParameters;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipe;
import net.minecraft.item.crafting.IRecipeType;
import net.minecraft.util.Hand;

public class FurnaceCommand extends CommandExecutor{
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
        if (it == null) { PlayerUtils.showInformation(player, MessageText.ITEM_CANNOT_BE_SMELT); return 1; }
        player.setItemInHand(Hand.MAIN_HAND, it);
        PlayerUtils.showInformation(player, MessageText.ITEM_SMELT);

        return 0;
    }
}
