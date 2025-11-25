package fr.summumnetwork.skyblockmod.server.gameplay.areas.flags;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockConstants;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SkyblockConstants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class AreaFlagEventHandler {

    /*public static final AreaManager areaManager = ServerProxy;

    @SubscribeEvent
    public static void onBlockBreak(final BlockEvent.BreakEvent e) {
        final ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        final BlockPos pos = e.getPos();
        final Optional<Area> optionalArea = areaManager.getAreaInRange(new Vector3d(pos.x(), pos.y(), pos.z()), player.getServerWorld().getDimensionKey().getLocation());

        if (!optionalArea.isPresent()) return;
        final Area area = optionalArea.get();

        if (!area.getFlags().get(AreaFlag.BLOCK_BREAK)) return;
        e.setCanceled(true);
    }*/
}
