package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaRegisterPacket;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;

public class AreaEventHandler {

    private static final GameplayManager gameplayManager = SkyblockMod.getServerManager().getGameplayManager();

    public static void sendAreasToPlayer(ServerPlayerEntity player){
        for (Area area : gameplayManager.getAreaManager().getAreas()) {
            final AreaPacketData data = new AreaPacketData(area);

            new S2CAreaRegisterPacket(data).sendToClient(player);
        }
    }
}
