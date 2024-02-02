package fr.summumnetwork.skyblockmod.server.listeners.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;

public class GameplayEventHandler {

    private static final GameplayManager gameplayManager = SkyblockMod.getServerManager().getGameplayManager();

    public static void handleSyncConnection(ServerPlayerEntity player) {
        if (!gameplayManager.getGameSyncManager().isSyncCompleted()) {
            player.connection.disconnect(new TranslationTextComponent("disconnect.sync.incomplete"));
        }
    }
}
