package fr.summumnetwork.skyblockmod.server.gameplay.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Sets;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreaResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreasArrayResponse;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class AreaRepository implements IRepository<Area> {

    private final GameplayManager gameplayManager;
    private final Set<Area> areas;

    public AreaRepository(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.areas = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.LOGGER.info("[AreaRepository] Loading areas from storage");
        CompletableFuture<AreasArrayResponse> fetchedAreasResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().loadAll(this, AreasArrayResponse.class);

        return fetchedAreasResponse.handle((fetchedAreas, throwable) -> {
            if (throwable != null) {
                this.gameplayManager.throwCriticalError("[AreaRepository] Failed to fetch areas from storage");
                return null;
            }
            SkyblockMod.LOGGER.info("[AreaRepository] Loaded " + fetchedAreas.getAreas().size() + " areas");

            this.areas.addAll(Objects.requireNonNull(fetchedAreas).getAreas());
            return null;
        });
    }

    @Override
    public CompletableFuture<Area> create(Area area) {
        SkyblockMod.LOGGER.info("[AreaRepository] Creating new area " + area.getName());
        final CompletableFuture<AreaResponse> createdAreaResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().create(this, AreaResponse.class, area);

        return createdAreaResponse.handle((createdArea, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[AreaRepository] Failed to create area " + area.getName());
                return null;
            }

            this.areas.add(createdArea.getArea());
            return createdArea.getArea();
        });
    }

    @Override
    public CompletableFuture<Area> update(Area area) {
        SkyblockMod.LOGGER.info("[AreaRepository] Updating area id " + area.getId());
        final Optional<Area> optionalLocalArea = this.areas.stream().filter(a -> Objects.equals(a.getId(), area.getId())).findFirst();

        if (!optionalLocalArea.isPresent()) {
            SkyblockMod.LOGGER.warn("[AreaRepository] Failed to update area id " + area.getId());
            return null;
        }
        final Area localArea = optionalLocalArea.get();

        final CompletableFuture<AreaResponse> updatedAreaResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().update(this, AreaResponse.class, area, String.valueOf(localArea.getId()));

        return updatedAreaResponse.handle((updatedArea, throwable) -> {
           if (throwable != null) {
               SkyblockMod.LOGGER.info("[AreaRepository] Failed to update area id " + area.getId());
               return null;
           }

           this.areas.remove(localArea);
           this.areas.add(updatedArea.getArea());
           return updatedArea.getArea();
        });
    }

    @Override
    public CompletableFuture<Area> delete(Area area) {
        SkyblockMod.LOGGER.info("[AreaRepository] Deleting area id " + area.getId());
        final Optional<Area> optionalLocalArea = this.areas.stream().filter(a -> Objects.equals(a.getId(), area.getId())).findFirst();

        if (!optionalLocalArea.isPresent()) {
            SkyblockMod.LOGGER.warn("[AreaRepository] Failed to update area id " + area.getId());
            return null;
        }
        final Area localArea = optionalLocalArea.get();

        final CompletableFuture<AreaResponse> deletedAreaResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().delete(this, AreaResponse.class, area, String.valueOf(localArea.getId()));

        return deletedAreaResponse.handle((deletedArea, throwable) -> {
           if (throwable != null) {
               SkyblockMod.LOGGER.info("[AreaRepository] Failed to delete area id " + area.getId());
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
