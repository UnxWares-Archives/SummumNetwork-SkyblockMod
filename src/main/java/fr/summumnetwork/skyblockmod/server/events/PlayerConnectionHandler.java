package fr.summumnetwork.skyblockmod.server.events;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaRegisterPacket;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.sync.players.PlayerSyncManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.event.entity.player.PlayerEvent;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class PlayerConnectionHandler {

    private static final PlayerSyncManager playerSyncManager = SkyblockMod.getServerManager().getGameplayManager().getPlayerSyncManager();
    private static final GameplayManager gameplayManager = SkyblockMod.getServerManager().getGameplayManager();

    public static void handlePlayerConnection(PlayerEvent.PlayerLoggedInEvent e) {
        final ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();

        if (!gameplayManager.getGameSyncManager().isSyncCompleted()) {
            System.out.println("[PlayerConnectionHandler] Sync incomplete");
            player.connection.disconnect(new TranslationTextComponent("disconnect.sync.incomplete"));
            return;
        }

        playerSyncManager.loggInPlayer(player).thenAccept((Void) -> {
            for (ServerPlayerEntity playerEntity : ServerManager.getServer().getPlayerList().getPlayers()) {
                PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.GREEN + "+" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de rentrer dans le jeu !");
            }

            for (Area area : gameplayManager.getAreaManager().getAreas()) {
                final AreaPacketData data = new AreaPacketData(area);

                new S2CAreaRegisterPacket(data).sendToClient(player);
            }
        }).exceptionally(exception -> {
            SkyblockMod.LOGGER.info("[PlayerConnectionHandler] Failed to logg in player " + player.getName());
            player.connection.disconnect(new TranslationTextComponent("disconnect.sync.player.failed"));
            return null;
        });
    }

    public static void handlePlayerDisconnection(PlayerEvent.PlayerLoggedOutEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();

        playerSyncManager.loggOutPlayer(player);

        for (ServerPlayerEntity playerEntity : ServerManager.getServer().getPlayerList().getPlayers()) {
            PlayerUtils.showInformationInChat(playerEntity, TextFormatting.WHITE + "[" + TextFormatting.RED + "-" + TextFormatting.WHITE + "] " + TextFormatting.GOLD + "[Créateur] " +/*Grades*/ player.getName().getString() + TextFormatting.WHITE + " vient de partir en voyage !");
        }
    }
}
