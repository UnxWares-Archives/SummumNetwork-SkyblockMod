package fr.summumnetwork.skyblockmod.server.enums;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

import java.util.stream.Stream;

public enum FarmAllowedCrops {

    WHEAT(Blocks.WHEAT),
    BEETROOTS(Blocks.BEETROOTS),
    CARROTS(Blocks.CARROTS),
    POTATOES(Blocks.POTATOES),
    PUMPKIN(Blocks.PUMPKIN),
    MELON(Blocks.MELON);

    Block block;

    FarmAllowedCrops(Block block) {
        this.block = block;
    }

    public static Stream<FarmAllowedCrops> stream() {
        return Stream.of(FarmAllowedCrops.values());
    }

    public Block getBlock() {
        return block;
    }
}
