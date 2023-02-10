package fr.summumnetwork.skyblockmod.server.enums;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.registries.ForgeRegistries;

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

    public static class BlockedInteractionsItemsHandler {

        public static void handlePlayerInteractions(PlayerInteractEvent e) {
            PlayerEntity player = e.getPlayer();
            Item item = player.getItemInHand(Hand.MAIN_HAND).getItem();

            BlockedInteractionsItems.stream()
                    .filter(i -> ForgeRegistries.ITEMS.getValue(new ResourceLocation(i.getItem())) == item)
                    .forEach(i -> {
                        switch (i.getRegion()) {
                            case ALL:
                                e.setCanceled(true);
                                break;
                            case WITHOUT_IS:
                                if (player.level.toString().equals("ServerLevel[bskyblock_world]")) return;
                                if (player.level.toString().equals("ServerLevel[bskyblock_world_end]")) return;
                                if (player.level.toString().equals("ServerLevel[bskyblock_world_nether]")) return;
                                e.setCanceled(true);
                                break;
                            case WITHOUT_IS_ARENA:
                                if (player.level.toString().equals("ServerLevel[bskyblock_world]")) return;
                                if (player.level.toString().equals("ServerLevel[bskyblock_world_end]")) return;
                                if (player.level.toString().equals("ServerLevel[bskyblock_world_nether]")) return;
                                if (player.level.toString().equals("ServerLevel[arena]")) return;
                                e.setCanceled(true);
                                break;
                        }
                    });
        }
    }
}