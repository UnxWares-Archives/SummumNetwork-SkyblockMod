package fr.summumnetwork.skyblockmod.server.gameplay.farm;

import fr.summumnetwork.skyblockmod.server.enums.FarmAllowedCrops;
import net.minecraft.block.Block;
import net.minecraft.block.CropsBlock;
import net.minecraft.block.StemGrownBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraftforge.event.world.BlockEvent;

;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class FarmManager {

    public static void blockBreak(BlockEvent.BreakEvent e) {
        PlayerEntity player = e.getPlayer();
        Block block = e.getState().getBlock();

        //if (PermissionsManager.asPlayerPermission(player.getStringUUID(), "summum.farm.break")) return;

        e.setCanceled(true);

        FarmAllowedCrops.stream()
                .filter(b -> block.is(b.getBlock()))
                .forEach(b -> {
                    if (e.getState().getBlock() instanceof StemGrownBlock) {

                        Block.dropResources(e.getState(), player.level, e.getPos());
                        e.setCanceled(false);

                    } else if (e.getState().getBlock() instanceof CropsBlock) {
                        CropsBlock cropsBlock = (CropsBlock) b.getBlock();

                        if (!cropsBlock.isMaxAge(e.getState())) return;

                        Block.dropResources(e.getState(), player.level, e.getPos());
                        player.level.setBlock(e.getPos(), cropsBlock.getStateForAge(0), 2);
                    }
                });
    }
}
