package fr.summumnetwork.skyblockmod.server.enums;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.stream.Stream;

public enum BlockedItems {

    BEDROCK("minecraft:bedrock");

    String item;

    BlockedItems(String item) {
        this.item = item;
    }

    public static Stream<BlockedItems> stream() {
        return Stream.of(BlockedItems.values());
    }

    public String getItem() {
        return item;
    }

    public static class BlockedItemsHandler {

        public static void handlePlayerTick(TickEvent.PlayerTickEvent e) {
            PlayerInventory inventory = e.player.inventory;
            NonNullList<ItemStack> items = inventory.mainInventory;

            for (ItemStack stack : items) {
                Item item = stack.getItem();

                BlockedItems.stream()
                        .filter(i -> ForgeRegistries.ITEMS.getValue(new ResourceLocation(i.getItem())) == item)
                        .forEach(i -> {
                            inventory.deleteStack(stack);
                        });
            }
        }
    }
}
