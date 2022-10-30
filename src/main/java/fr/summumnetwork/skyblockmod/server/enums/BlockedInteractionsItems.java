package fr.summumnetwork.skyblockmod.server.enums;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.stream.Stream;

public enum BlockedInteractionsItems {

    ENDER_PEARL("minecraft:ender_pearl", WorldsRegion.WITHOUT_IS);

    String item;
    WorldsRegion region;

    BlockedInteractionsItems(String item, WorldsRegion region){
        this.item = item;
        this.region = region;
    }

    public static Stream<BlockedInteractionsItems> stream() {
        return Stream.of(BlockedInteractionsItems.values());
    }

    public String getItem() {
        return item;
    }

    public WorldsRegion getRegion() {
        return region;
    }
}

