package fr.summumnetwork.skyblockmod.server.handlers;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.afklocations.AFKLocationsManager;
import fr.summumnetwork.skyblockmod.server.handlers.events.PlayerMoveEvent;
import fr.summumnetwork.skyblockmod.server.handlers.events.PlayerStayEvent;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class AFKEventHandler {

    private static Map<ServerPlayerEntity, Integer> time = Maps.newHashMap();

    public static void handlePlayerAFKConnection(PlayerEvent.PlayerLoggedInEvent event) {
        time.put((ServerPlayerEntity) event.getPlayer(), 0);
    }

    public static void handlePlayerAFKDisconnection(PlayerEvent.PlayerLoggedOutEvent event) {
        time.remove((ServerPlayerEntity) event.getPlayer());
    }

    public static void handlePlayerAFKMove(PlayerMoveEvent event) {
        if (!time.containsKey(event.getPlayer())) {
            time.put(event.getPlayer(), 0);
            return;
        }
        if (time.get(event.getPlayer()) != 0) {
            time.replace(event.getPlayer(), 0);
        }
    }

    public static void handlePlayerAFKStay(PlayerStayEvent event){
        if(time.get(event.getPlayer()) >= 1200) {
            if (time.get(event.getPlayer()) < 1300) {
                SkyblockMod.getServerManager().getGameplayManager().getAfkLocationsManager().teleportAtAFK(event.getPlayer());
                time.replace(event.getPlayer(), 1300);
            }
            return;
        }
        time.replace(event.getPlayer(), time.get(event.getPlayer()) + 1);
    }

    public static void setTime(ServerPlayerEntity player, Integer newTime) {
        time.replace(player, newTime);
    }
}
