package fr.summumnetwork.skyblockmod.server.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Sets;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.ServerProxy;
import fr.summumnetwork.basemod.server.sync.server.IRepository;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.api.responses.areas.AreaResponse;
import fr.summumnetwork.skyblockmod.server.api.responses.areas.AreasArrayResponse;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class AreaRepository implements IRepository<Area> {
    
    private final Set<Area> areas;

    public AreaRepository() {
        this.areas = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.getInstance().getLogger().info("[AreaRepository] Loading areas from storage");
        CompletableFuture<AreasArrayResponse> fetchedAreasResponse = ServerManager.getServerSyncManager().loadAll(this, AreasArrayResponse.class);

        return fetchedAreasResponse.handle((fetchedAreas, throwable) -> {
            if (throwable != null) {
                throw new RuntimeException("[AreaRepository] Failed to fetch areas from storage");
            }
            SkyblockMod.getInstance().getLogger().info("[AreaRepository] Loaded " + fetchedAreas.getAreas().size() + " areas");

            this.areas.addAll(Objects.requireNonNull(fetchedAreas).getAreas());
            return null;
        });
    }

    @Override
    public CompletableFuture<Area> create(Area area) {
        SkyblockMod.getInstance().getLogger().info("[AreaRepository] Creating new area " + area.getName());
        final CompletableFuture<AreaResponse> createdAreaResponse = ServerManager.getServerSyncManager().create(this, AreaResponse.class, area);

        return createdAreaResponse.handle((createdArea, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[AreaRepository] Failed to create area " + area.getName());
                return null;
            }

            this.areas.add(createdArea.getArea());
            return createdArea.getArea();
        });
    }

    @Override
    public CompletableFuture<Area> update(Area area) {
        SkyblockMod.getInstance().getLogger().info("[AreaRepository] Updating area id " + area.getId());
        final Optional<Area> optionalLocalArea = this.areas.stream().filter(a -> Objects.equals(a.getId(), area.getId())).findFirst();

        if (!optionalLocalArea.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[AreaRepository] Failed to update area id " + area.getId());
            return null;
        }
        final Area localArea = optionalLocalArea.get();

        final CompletableFuture<AreaResponse> updatedAreaResponse = ServerManager.getServerSyncManager().update(this, AreaResponse.class, area, String.valueOf(localArea.getId()));

        return updatedAreaResponse.handle((updatedArea, throwable) -> {
           if (throwable != null) {
               SkyblockMod.getInstance().getLogger().info("[AreaRepository] Failed to update area id " + area.getId());
               return null;
           }

           this.areas.remove(localArea);
           this.areas.add(updatedArea.getArea());
           return updatedArea.getArea();
        });
    }

    @Override
    public CompletableFuture<Area> delete(Area area) {
        SkyblockMod.getInstance().getLogger().info("[AreaRepository] Deleting area id " + area.getId());
        final Optional<Area> optionalLocalArea = this.areas.stream().filter(a -> Objects.equals(a.getId(), area.getId())).findFirst();

        if (!optionalLocalArea.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[AreaRepository] Failed to update area id " + area.getId());
            return null;
        }
        final Area localArea = optionalLocalArea.get();

        final CompletableFuture<AreaResponse> deletedAreaResponse = ServerManager.getServerSyncManager().delete(this, AreaResponse.class, area, String.valueOf(localArea.getId()));

        return deletedAreaResponse.handle((deletedArea, throwable) -> {
           if (throwable != null) {
               SkyblockMod.getInstance().getLogger().info("[AreaRepository] Failed to delete area id " + area.getId());
               return null;
           }

           this.areas.remove(localArea);
           return deletedArea.getArea();
        });
    }

    public Optional<Area> getAreaById(String id) {
        return this.areas.stream().filter(a -> Objects.equals(a.getId(), id)).findFirst();
    }

    @Override
    public String getEndpoint() {
        return "areas";
    }

    public Set<Area> getAreas() {
        return areas;
    }
}
