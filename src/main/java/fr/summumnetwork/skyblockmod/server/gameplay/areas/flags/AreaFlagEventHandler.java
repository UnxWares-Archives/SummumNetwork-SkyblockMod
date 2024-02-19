package fr.summumnetwork.skyblockmod.server.gameplay.areas.flags;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Optional;

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class AreaFlagEventHandler {

    public static final AreaManager areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();

    @SubscribeEvent
    public static void onBlockBreak(final BlockEvent.BreakEvent e) {
        final ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        final BlockPos pos = e.getPos();
        final Optional<Area> optionalArea = areaManager.getAreaInRange(new Vector3d(pos.getX(), pos.getY(), pos.getZ()), player.getServerWorld().getDimensionKey().getLocation());

        if (!optionalArea.isPresent()) return;
        final Area area = optionalArea.get();

        if (!area.getFlags().get(AreaFlag.BLOCK_BREAK)) return;
        e.setCanceled(true);
    }
}
