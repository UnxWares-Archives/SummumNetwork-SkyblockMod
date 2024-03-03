package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;

public class GameplayEventHandler {

    private static final GameplayManager gameplayManager = SkyblockMod.getServerManager().getGameplayManager();

    public static void handlePlayerConnection(ServerPlayerEntity player) {
        /* Verify if server is ready to receive player */
        if (!gameplayManager.getServerSyncManager().isSyncCompleted()) {
            player.connection.disconnect(new TranslationTextComponent("disconnect.sync.incomplete"));
            return;
        }

        gameplayManager.createPlayerManager(player);
    }

    public static void handlePlayerDisconnection(ServerPlayerEntity player) {
        gameplayManager.removePlayerManager(player);
    }
}
