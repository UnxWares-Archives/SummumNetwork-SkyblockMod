package fr.summumnetwork.skyblockmod.common.items;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.LogicalSidedProvider;
import org.jetbrains.annotations.NotNull;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class CoinItem extends Item {

    public CoinItem(Properties p_i48487_1_) {
        super(p_i48487_1_);
    }

    @Override
    public @NotNull ActionResult<ItemStack> onItemRightClick(World p_77659_1_, PlayerEntity p_77659_2_, Hand p_77659_3_) {
        World world = p_77659_1_;
        PlayerEntity player = p_77659_2_;
        ItemStack stack = player.getHeldItem(p_77659_3_);

        if (!world.isRemote) {
            player.inventory.deleteStack(stack);

            MinecraftServer source = LogicalSidedProvider.INSTANCE.get(LogicalSide.SERVER);
            source.getCommandManager().handleCommand(source.getCommandSource(), "eco " + player.getGameProfile().getName() + " give " + stack.getCount() *1000);
        }

        return super.onItemRightClick(p_77659_1_, p_77659_2_, p_77659_3_);
    }
}
