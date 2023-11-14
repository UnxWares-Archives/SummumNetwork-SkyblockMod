package fr.summumnetwork.skyblockmod.server.gameplay.warps;

import com.google.common.collect.Sets;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.warps.WarpResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.warps.WarpsArrayResponse;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class WarpsRepository implements IRepository<Warp> {

    private final GameplayManager gameplayManager;
    private final Set<Warp> warps;

    public WarpsRepository(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.warps = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.LOGGER.info("[WarpRepository] Loading warps from storage");
        CompletableFuture<WarpsArrayResponse> fetchedWarpsResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().loadAll(this, WarpsArrayResponse.class);

        return fetchedWarpsResponse.handle((fetchedWarps, throwable) -> {
            if (throwable != null) {
                this.gameplayManager.throwCriticalError("[WarpsRepository] Failed to fetch warps from storage");
                return null;
            }
            SkyblockMod.LOGGER.info("[WarpsRepository] Loaded " + fetchedWarps.getWarps().size() + " warps");

            this.warps.addAll(Objects.requireNonNull(fetchedWarps).getWarps());
            return null;
        });
    }

    @Override
    public CompletableFuture<Warp> create(Warp warp) {
        SkyblockMod.LOGGER.info("[WarpsRepository] Creating new warp " + warp.getId());
        final CompletableFuture<WarpResponse> createdWarpResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().create(this, WarpResponse.class, warp);

        return createdWarpResponse.handle((createdWarp, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[WarpsRepository] Failed to create warp " + warp.getId());
                return null;
            }

            this.warps.add(createdWarp.getWarp());
            return createdWarp.getWarp();
        });
    }

    @Override
    public CompletableFuture<Warp> update(Warp warp) {
        SkyblockMod.LOGGER.info("[WarpRepository] Updating warp id " + warp.getId());
        final Optional<Warp> optionalLocalWarp = this.warps.stream().filter(a -> a.getId() == warp.getId()).findFirst();

        if (!optionalLocalWarp.isPresent()) {
            SkyblockMod.LOGGER.warn("[WarpRepository] Failed to update warp id " + warp.getId());
            return null;
        }
        final Warp localWarp = optionalLocalWarp.get();

        final CompletableFuture<WarpResponse> updatedWarpResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().update(this, WarpResponse.class, warp, String.valueOf(localWarp.getId()));

        return updatedWarpResponse.handle((updatedWarp, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[WarpRepository] Failed to update warp id " + warp.getId());
                return null;
            }

            this.warps.remove(localWarp);
            this.warps.add(updatedWarp.getWarp());
            return updatedWarp.getWarp();
        });
    }

    @Override
    public CompletableFuture<Warp> delete(Warp warp) {
        SkyblockMod.LOGGER.info("[WarpRepository] Deleting warp id " + warp.getId());
        final Optional<Warp> optionalLocalWarp = this.warps.stream().filter(a -> a.getId() == warp.getId()).findFirst();

        if (!optionalLocalWarp.isPresent()) {
            SkyblockMod.LOGGER.warn("[WarpRepository] Failed to update warp id " + warp.getId());
            return null;
        }
        final Warp localWarp = optionalLocalWarp.get();

        final CompletableFuture<WarpResponse> deletedWarpResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().delete(this, WarpResponse.class, warp, String.valueOf(localWarp.getId()));

        return deletedWarpResponse.handle((deletedWarp, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[WarpRepository] Failed to delete warp id " + warp.getId());
                return null;
            }

            this.warps.remove(localWarp);
            return deletedWarp.getWarp();
        });
    }

    public Optional<Warp> getWarpByName(String name) {
        return this.warps.stream().filter(a -> Objects.equals(a.getName(), name)).findFirst();
    }

    @Override
    public String getEndpoint() {
        return "warps";
    }

    public Set<Warp> getWarps() {
        return warps;
    }
}
