package fr.summumnetwork.skyblockmod.server.gameplay.sync;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions.GameApiException;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.game.SyncProfileResponse;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerSyncManager {

    private static final String REPOSITORIES_ENDPOINT = "/game/server/repositories/%s";
    private static final String REPOSITORIES_ID_ENDPOINT = REPOSITORIES_ENDPOINT + "/%s";

    private final GameplayManager gameplayManager;

    private ExecutorService executorService;
    private List<IRepository> repositories;
    private boolean syncCompleted;

    public ServerSyncManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
    }

    public void init() {
        SkyblockMod.LOGGER.info("[GameSyncManager] Initializing GameSyncManager !");

        final BasicThreadFactory factory = new BasicThreadFactory.Builder()
                .namingPattern("SummumNetwork-ServerSyncService-%d")
                .priority(Thread.MAX_PRIORITY)
                .build();

        this.executorService = Executors.newFixedThreadPool(4, factory);
        this.repositories = Lists.newArrayList();
    }

    public void sync() {
        if (this.syncCompleted) return;

        SkyblockMod.LOGGER.info("[GameSyncManager] Syncing data of repositories");
        SyncProfileResponse response = this.gameplayManager.getGameApiManager().makeRequest("/game/server/profile", null, SyncProfileResponse.class);

        if (response == null || response.getError() != null || response.getId() == null) {
            this.gameplayManager.throwCriticalError("[GameSyncManager] Failed to sync data of repositories");
            return;
        }

        CompletableFuture.allOf(this.repositories.stream().map(IRepository::loadAll).toArray(CompletableFuture[]::new)).whenComplete((a, throwable) -> {
            if (throwable != null) this.gameplayManager.throwCriticalError("[GameSyncManager] Failed to sync data of repositories");

            SkyblockMod.LOGGER.info("[GameSyncManager] Sync of repositories completed");
            this.syncCompleted = true;
        });
    }

    public void shutdown() {
        this.executorService.shutdown();
    }

    public IRepository addRepository(IRepository repository) {
        this.repositories.add(repository);
        return repository;
    }

    public <T extends GameApiResponse> CompletableFuture<T> loadAll(IRepository repository, final Class<T> responseT) {
        return CompletableFuture.supplyAsync(() -> {
            final String endpoint = repository.getEndpoint();
            SkyblockMod.LOGGER.info("[GameSyncManager] Loading data for " + endpoint);

            try {
                final T response = this.gameplayManager.getGameApiManager().makeRequest(String.format(REPOSITORIES_ENDPOINT, endpoint), null, responseT);

                if (response == null || response.getError() != null) throw new GameApiException("Failed to load data for " + endpoint);

                return response;
            } catch (GameApiException e) {
                throw new CompletionException(e);
            }
        }, this.executorService).exceptionally(ex -> {
            this.gameplayManager.throwCriticalError("[GameSyncManager] Failed to sync repositories");
            return null;
        });
    }

    public <T extends GameApiResponse> CompletableFuture<T> create(IRepository repository, final Class<T> responseT, Object body) {
        return CompletableFuture.supplyAsync(() -> {
            final String endpoint = repository.getEndpoint();

            try {
                final T response = this.gameplayManager.getGameApiManager().makeRequest(String.format(REPOSITORIES_ENDPOINT, endpoint), body, responseT);

                if (response == null || response.getError() != null) throw new GameApiException("Failed to load data for " + endpoint);

                return response;
            } catch (GameApiException e) {
                throw new CompletionException(e);
            }
        }, this.executorService);
    }

    public <T extends GameApiResponse> CompletableFuture<T> update(IRepository repository, final Class<T> responseT, Object body, String id) {
        return CompletableFuture.supplyAsync(() -> {
            final String endpoint = repository.getEndpoint();

            try {
                final T response = this.gameplayManager.getGameApiManager().makeRequest(String.format(REPOSITORIES_ID_ENDPOINT, endpoint, id), body, responseT, "PATCH");

                if (response == null || response.getError() != null) throw new GameApiException("Failed to load data for " + endpoint);

                return response;
            } catch (GameApiException e) {
                throw new CompletionException(e);
            }
        }, this.executorService);
    }

    public < T extends GameApiResponse > CompletableFuture<T> delete(IRepository repository, final Class<T> responseT, Object body, String id) {
        return CompletableFuture.supplyAsync(() -> {
            final String endpoint = repository.getEndpoint();

            try {
                final T response = this.gameplayManager.getGameApiManager().makeRequest(String.format(REPOSITORIES_ID_ENDPOINT, endpoint, id), body, responseT, "DELETE");

                if (response == null || response.getError() != null)
                    throw new GameApiException("Failed to load data for " + endpoint);

                return response;
            } catch (GameApiException e) {
                throw new CompletionException(e);
            }
        }, this.executorService);
    }

    public boolean isSyncCompleted() {
        return syncCompleted;
    }
}
