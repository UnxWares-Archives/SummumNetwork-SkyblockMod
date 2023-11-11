package fr.summumnetwork.skyblockmod.server.gameplay.sync.players;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Sets;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.players.PlayerDataResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.players.PlayerDatasArrayResponse;
import fr.summumnetwork.skyblockmod.server.objects.PlayerData;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class PlayerDataRepository implements IRepository<PlayerData> {

    private final GameplayManager gameplayManager;
    private final Set<PlayerData> playerDatas;

    public PlayerDataRepository(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.playerDatas = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.LOGGER.info("[PlayerDataRepository] Loading playerDatas from storage");
        CompletableFuture<PlayerDatasArrayResponse> fetchedPlayerDatasResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().loadAll(this, PlayerDatasArrayResponse.class);
        return fetchedPlayerDatasResponse.handle((fetchedPlayerDatas, throwable) -> {
            if (throwable != null) {
                this.gameplayManager.throwCriticalError("[PlayerDataRepository] Failed to fetch playerDatas from storage");
                return null;
            }
            SkyblockMod.LOGGER.info("[PlayerDataRepository] Loaded " + fetchedPlayerDatas.getPlayerDatas().size() + " playerDatas");

            this.playerDatas.addAll(Objects.requireNonNull(fetchedPlayerDatas).getPlayerDatas());
            return null;
        });
    }

    @Override
    public CompletableFuture<PlayerData> create(PlayerData playerData) {
        SkyblockMod.LOGGER.info("[PlayerDataRepository] Creating new playerData " + playerData.getUuid());
        final CompletableFuture<PlayerDataResponse> createdPlayerDataResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().create(this, PlayerDataResponse.class, playerData);

        return createdPlayerDataResponse.handle((createdPlayerData, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[PlayerDataRepository] Failed to create playerData " + playerData.getUuid());
                return null;
            }

            this.playerDatas.add(createdPlayerData.getPlayerData());
            return createdPlayerData.getPlayerData();
        });
    }

    @Override
    public CompletableFuture<PlayerData> update(PlayerData playerData) {
        SkyblockMod.LOGGER.info("[PlayerDataRepository] Updating playerData id " + playerData.getId());
        final Optional<PlayerData> optionalLocalPlayerData = this.playerDatas.stream().filter(a -> a.getId() == playerData.getId()).findFirst();

        if (!optionalLocalPlayerData.isPresent()) {
            SkyblockMod.LOGGER.warn("[PlayerDataRepository] Failed to update playerData id " + playerData.getId());
            return null;
        }
        final PlayerData localplayerData = optionalLocalPlayerData.get();

        final CompletableFuture<PlayerDataResponse> updatedPlayerDataResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().update(this, PlayerDataResponse.class, playerData, String.valueOf(localplayerData.getId()));

        return updatedPlayerDataResponse.handle((updatedPlayerData, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[PlayerDataRepository] Failed to update playerData id " + playerData.getId());
                return null;
            }

            this.playerDatas.remove(localplayerData);
            this.playerDatas.add(updatedPlayerData.getPlayerData());
            return updatedPlayerData.getPlayerData();
        });
    }

    @Override
    public CompletableFuture<PlayerData> delete(PlayerData playerData) {
        SkyblockMod.LOGGER.info("[PlayerDataRepository] Deleting playerData id " + playerData.getId());
        final Optional<PlayerData> optionalLocalPlayerData = this.playerDatas.stream().filter(a -> a.getId() == playerData.getId()).findFirst();

        if (!optionalLocalPlayerData.isPresent()) {
            SkyblockMod.LOGGER.warn("[PlayerDataRepository] Failed to update playerData id " + playerData.getId());
            return null;
        }
        final PlayerData localplayerData = optionalLocalPlayerData.get();

        final CompletableFuture<PlayerDataResponse> deletedPlayerDataResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().delete(this, PlayerDataResponse.class, playerData, String.valueOf(localplayerData.getId()));

        return deletedPlayerDataResponse.handle((deletedPlayerData, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[PlayerDataRepository] Failed to delete playerData id " + playerData.getId());
                return null;
            }

            this.playerDatas.remove(localplayerData);
            return deletedPlayerData.getPlayerData();
        });
    }

    public Optional<PlayerData> getPlayerDataByUuid(String uuid) {
        return this.playerDatas.stream().filter(playerData -> playerData.getUuid().equals(uuid)).findFirst();
    }

    @Override
    public String getEndpoint() {
        return "players";
    }

    public Set<PlayerData> getPlayerDatas() {
        return playerDatas;
    }
}
