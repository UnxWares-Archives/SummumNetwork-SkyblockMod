package fr.summumnetwork.skyblockmod.common.items;

import fr.summumnetwork.skyblockmod.client.RPCManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.LogicalSidedProvider;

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

public class SummumCoinItem extends Item {

    public SummumCoinItem(Properties p_i48487_1_) {
        super(p_i48487_1_);
    }

    @Override
    public ActionResult<ItemStack> use(World p_77659_1_, PlayerEntity p_77659_2_, Hand p_77659_3_) {
        World world = p_77659_1_;
        PlayerEntity player = p_77659_2_;
        ItemStack stack = player.getItemInHand(p_77659_3_);

        if (!world.isClientSide) {
            player.inventory.removeItem(stack);

            MinecraftServer source = LogicalSidedProvider.INSTANCE.get(LogicalSide.SERVER);
            source.getCommands().performCommand(source.createCommandSourceStack(), "eco " + player.getGameProfile().getName() + " give " + stack.getCount() *1000);
        }

        return super.use(p_77659_1_, p_77659_2_, p_77659_3_);
    }
}
