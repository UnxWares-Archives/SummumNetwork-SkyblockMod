package fr.summumnetwork.skyblockmod.common.groups;

import fr.summumnetwork.skyblockmod.core.init.ModItems;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

public class ModItemGroup {

    public static final ItemGroup ITEMS_TAB = new ItemGroup("summum_items_tab") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.COIN.get());
        }
    };

}
