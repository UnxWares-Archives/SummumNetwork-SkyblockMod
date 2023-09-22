package fr.summumnetwork.skyblockmod.server.events;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaPacket;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.PlayerEvent;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class PlayerConnectionHandler {

    private static final AreaManager areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();

    public static void handlePlayerConnection(PlayerEvent.PlayerLoggedInEvent e) {
        final ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();

        for (ServerPlayerEntity playerEntity : ServerManager.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.GREEN + "+" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de rentrer dans le jeu !");
        }

        for (Area area : areaManager.getAreas()) {
            final AreaPacketData data = new AreaPacketData(area);

            new S2CAreaPacket(S2CAreaPacket.PacketType.REGISTER, data).sendToClient(player);
        }
    }

    public static void handlePlayerDisconnection(PlayerEvent.PlayerLoggedOutEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();

        for (ServerPlayerEntity playerEntity : ServerManager.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.RED + "-" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de partir en voyage !");
        }
    }
}
