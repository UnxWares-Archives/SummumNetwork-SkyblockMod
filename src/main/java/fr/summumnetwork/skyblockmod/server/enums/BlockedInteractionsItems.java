package fr.summumnetwork.skyblockmod.server.enums;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.stream.Stream;

public enum BlockedInteractionsItems {

    ENDER_PEARL(Items.ENDER_PEARL, WorldsRegion.WITHOUT_IS);

    Item item;
    WorldsRegion region;

    BlockedInteractionsItems(Item item, WorldsRegion region){
        this.item = item;
        this.region = region;
    }

    public static Stream<BlockedInteractionsItems> stream() {
        return Stream.of(BlockedInteractionsItems.values());
    }

    public Item getItem() {
        return item;
    }

    public WorldsRegion getRegion() {
        return region;
    }
}

