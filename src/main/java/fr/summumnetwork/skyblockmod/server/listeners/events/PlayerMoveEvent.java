package fr.summumnetwork.skyblockmod.server.listeners.events;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class PlayerMoveEvent extends Event {
    private static final Map<ServerPlayerEntity, Vector3d> playerPositionList = Maps.newHashMap();
    private final ServerPlayerEntity player;

    public PlayerMoveEvent(ServerPlayerEntity player) {
        this.player = player;
    }

    public ServerPlayerEntity getPlayer() {
        return player;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) return;
        ServerPlayerEntity player = (ServerPlayerEntity) event.player;
        if (!playerPositionList.containsKey(player)){
            playerPositionList.put(player, player.getPositionVec());
            return;
        }
        if (playerPositionList.get(player) != player.getPositionVec()) {
            playerPositionList.replace(player, player.getPositionVec());
            MinecraftForge.EVENT_BUS.post(new PlayerMoveEvent(player));
        } else {
            MinecraftForge.EVENT_BUS.post(new PlayerStayEvent(player));
        }
    }
}
