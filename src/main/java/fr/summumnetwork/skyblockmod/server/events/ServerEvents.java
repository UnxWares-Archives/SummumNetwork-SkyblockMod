package fr.summumnetwork.skyblockmod.server.events;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.farm.FarmManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class ServerEvents {

    @SubscribeEvent
    public static void onBlockBreak(final BlockEvent.BreakEvent e) {
        PlayerEntity player = e.getPlayer();

        switch (player.level.toString()) {
            case "ServerLevel[farm]":
                FarmManager.blockBreak(e);
                break;
        }
    }
}
