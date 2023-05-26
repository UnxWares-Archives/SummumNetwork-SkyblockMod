package fr.summumnetwork.skyblockmod.common.groups;

import fr.summumnetwork.skyblockmod.core.init.BlocksRegistry;
import fr.summumnetwork.skyblockmod.core.init.ItemsRegistry;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

import javax.annotation.Nullable;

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

public class ModGroups {

    public static final ItemGroup ITEMS_TAB = new ItemGroup("summum_items_tab") {
        @Override
        @Nullable
        public ItemStack makeIcon() {
            return new ItemStack(ItemsRegistry.COIN.get());
        }
    };

    public static final ItemGroup BLOCKS_TAB = new ItemGroup("summum_blocks_tab") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(BlocksRegistry.CRATE_BLOCK.get().asItem());
        }
    };
}
