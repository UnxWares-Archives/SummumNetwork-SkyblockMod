package fr.summumnetwork.skyblockmod.common.groups;

import fr.summumnetwork.skyblockmod.core.init.ModItems;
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

public class ModItemGroup {

    public static final ItemGroup ITEMS_TAB = new ItemGroup("summum_items_tab") {
        @Override
        @Nullable
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.COIN.get());
        }
    };

}
