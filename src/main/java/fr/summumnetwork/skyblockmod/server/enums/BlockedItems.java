package fr.summumnetwork.skyblockmod.server.enums;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.stream.Stream;

public enum BlockedItems {

    BEDROCK(Items.BEDROCK);

    Item item;

    BlockedItems(Item item) {
        this.item = item;
    }

    public static Stream<BlockedItems> stream() {
        return Stream.of(BlockedItems.values());
    }

    public Item getItem() {
        return item;
    }
}
