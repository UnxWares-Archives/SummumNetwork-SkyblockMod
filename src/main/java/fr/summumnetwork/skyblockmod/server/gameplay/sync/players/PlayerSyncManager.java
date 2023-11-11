package fr.summumnetwork.skyblockmod.server.gameplay.sync.players;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.objects.PlayerData;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.TranslationTextComponent;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PlayerSyncManager {

    private final GameplayManager gameplayManager;
    private final PlayerDataRepository repository;
    private final Map<ServerPlayerEntity, PlayerData> loggedPlayers;

    private ExecutorService executorService;

    public PlayerSyncManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.repository = new PlayerDataRepository(gameplayManager);
        this.loggedPlayers = Maps.newConcurrentMap();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[PlayerSyncManager] Initializing PlayerSyncManager !");

        this.gameplayManager.getGameSyncManager().addRepository(this.repository);

        final BasicThreadFactory factory = new BasicThreadFactory.Builder()
                .namingPattern("SummumNetwork-PlayerSyncService-%d")
                .priority(Thread.MAX_PRIORITY)
                .build();

        this.executorService = Executors.newFixedThreadPool(2, factory);
    }

    public CompletableFuture<Void> loggInPlayer(ServerPlayerEntity player) {
        return CompletableFuture.runAsync(() -> {
            if (this.isPlayerLogged(player)) return;
            final Optional<PlayerData> optionalPlayerData = this.repository.getPlayerDataByUuid(player.getStringUUID());

            if (!optionalPlayerData.isPresent()) {
                SkyblockMod.LOGGER.info("[PlayerSyncManager] Creating new player data for player " + player.getStringUUID());
                final CompletableFuture<PlayerData> createdPlayerDataFuture = this.repository.create(new PlayerData(0, player.getStringUUID()));

                createdPlayerDataFuture.thenAccept(createdPlayerData -> {
                    SkyblockMod.LOGGER.info("[PlayerSyncManager] Successfully created player data for player " + player.getStringUUID());

                    this.loggedPlayers.put(player, createdPlayerData);
                }).exceptionally(exception -> {
                    SkyblockMod.LOGGER.info("[PlayerSyncManager] Failed to create player data for player " + player.getStringUUID());
                    player.connection.disconnect(new TranslationTextComponent("disconnect.sync.player.failed"));

                    return null;
                });
                return;
            }

            final PlayerData playerData = optionalPlayerData.get();
            this.loggedPlayers.put(player, playerData);
        }, this.executorService);
    }

    public void loggOutPlayer(ServerPlayerEntity player) {
        this.loggedPlayers.remove(player);
    }

    public boolean isPlayerLogged(ServerPlayerEntity player) {
        return this.loggedPlayers.containsKey(player);
    }

    public Optional<PlayerData> getPlayerData(ServerPlayerEntity player) {
        return Optional.ofNullable(this.loggedPlayers.get(player));
    }
}
