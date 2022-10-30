package fr.summumnetwork.skyblockmod.server.enums;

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
}
