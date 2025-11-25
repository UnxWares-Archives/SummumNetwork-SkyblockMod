package fr.summumnetwork.skyblockmod.server.gameplay.warps;

import com.google.common.collect.Sets;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.sync.server.IRepository;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.api.responses.warps.WarpResponse;
import fr.summumnetwork.skyblockmod.server.api.responses.warps.WarpsArrayResponse;
import fr.summumnetwork.skyblockmod.server.objects.Warp;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class WarpsRepository implements IRepository<Warp> {

    private final Set<Warp> warps;

    public WarpsRepository() {
        this.warps = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.getInstance().getLogger().info("[WarpRepository] Loading warps from storage");
        CompletableFuture<WarpsArrayResponse> fetchedWarpsResponse = ServerManager.getServerSyncManager().loadAll(this, WarpsArrayResponse.class);

        return fetchedWarpsResponse.handle((fetchedWarps, throwable) -> {
            if (throwable != null) {
                throw new RuntimeException("[WarpsRepository] Failed to fetch warps from storage");
            }
            SkyblockMod.getInstance().getLogger().info("[WarpsRepository] Loaded " + fetchedWarps.getWarps().size() + " warps");

            this.warps.addAll(Objects.requireNonNull(fetchedWarps).getWarps());
            return null;
        });
    }

    @Override
    public CompletableFuture<Warp> create(Warp warp) {
        SkyblockMod.getInstance().getLogger().info("[WarpsRepository] Creating new warp " + warp.getId());
        final CompletableFuture<WarpResponse> createdWarpResponse = ServerManager.getServerSyncManager().create(this, WarpResponse.class, warp);

        return createdWarpResponse.handle((createdWarp, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[WarpsRepository] Failed to create warp " + warp.getId());
                return null;
            }

            this.warps.add(createdWarp.getWarp());
            return createdWarp.getWarp();
        });
    }

    @Override
    public CompletableFuture<Warp> update(Warp warp) {
        SkyblockMod.getInstance().getLogger().info("[WarpRepository] Updating warp id " + warp.getId());
        final Optional<Warp> optionalLocalWarp = this.warps.stream().filter(a -> a.getId() == warp.getId()).findFirst();

        if (!optionalLocalWarp.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[WarpRepository] Failed to update warp id " + warp.getId());
            return null;
        }
        final Warp localWarp = optionalLocalWarp.get();

        final CompletableFuture<WarpResponse> updatedWarpResponse = ServerManager.getServerSyncManager().update(this, WarpResponse.class, warp, String.valueOf(localWarp.getId()));

        return updatedWarpResponse.handle((updatedWarp, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[WarpRepository] Failed to update warp id " + warp.getId());
                return null;
            }

            this.warps.remove(localWarp);
            this.warps.add(updatedWarp.getWarp());
            return updatedWarp.getWarp();
        });
    }

    @Override
    public CompletableFuture<Warp> delete(Warp warp) {
        SkyblockMod.getInstance().getLogger().info("[WarpRepository] Deleting warp id " + warp.getId());
        final Optional<Warp> optionalLocalWarp = this.warps.stream().filter(a -> a.getId() == warp.getId()).findFirst();

        if (!optionalLocalWarp.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[WarpRepository] Failed to update warp id " + warp.getId());
            return null;
        }
        final Warp localWarp = optionalLocalWarp.get();

        final CompletableFuture<WarpResponse> deletedWarpResponse = ServerManager.getServerSyncManager().delete(this, WarpResponse.class, warp, String.valueOf(localWarp.getId()));

        return deletedWarpResponse.handle((deletedWarp, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[WarpRepository] Failed to delete warp id " + warp.getId());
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
