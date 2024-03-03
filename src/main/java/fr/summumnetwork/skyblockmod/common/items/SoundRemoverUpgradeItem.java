package fr.summumnetwork.skyblockmod.common.items;

import fr.summumnetwork.skyblockmod.SkyblockMod;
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

public class SoundRemoverUpgradeItem extends Item {

    public SoundRemoverUpgradeItem(Properties p_i48487_1_) {
        super(p_i48487_1_);
    }

    @Override
    public @NotNull ActionResult<ItemStack> onItemRightClick(World p_77659_1_, PlayerEntity p_77659_2_, Hand p_77659_3_) {
        return super.onItemRightClick(p_77659_1_, p_77659_2_, p_77659_3_);
    }
}
