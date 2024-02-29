package fr.summumnetwork.skyblockmod.core.registries;

import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

import javax.annotation.Nullable;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class GroupsRegistry {

    public static final ItemGroup ITEMS_TAB = new ItemGroup("summum_items_tab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ItemsRegistry.SOUND_REMOVER_UPGRADE.get());
        }
    };

    public static final ItemGroup BLOCKS_TAB = new ItemGroup("summum_blocks_tab") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(BlocksRegistry.SOUND_REMOVER_BLOCK.get());
        }
    };
}
