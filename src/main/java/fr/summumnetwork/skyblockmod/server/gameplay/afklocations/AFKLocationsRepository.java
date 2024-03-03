package fr.summumnetwork.skyblockmod.server.gameplay.afklocations;

import com.google.common.collect.Sets;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation.AFKLocationResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation.AFKLocationsArrayResponse;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;

import java.util.*;
import java.util.concurrent.CompletableFuture;

public class AFKLocationsRepository implements IRepository<AFKLocation> {

    private final GameplayManager gameplayManager;
    private final Set<AFKLocation> afkLocations;

    public AFKLocationsRepository(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.afkLocations = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.LOGGER.info("[AFKLocationsRepository] Loading afk locations from storage");
        CompletableFuture<AFKLocationsArrayResponse> fetchedAFKLocationsResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().loadAll(this, AFKLocationsArrayResponse.class);

        return fetchedAFKLocationsResponse.handle((fetchedAFKLocations, throwable) -> {
            if (throwable != null) {
                this.gameplayManager.throwCriticalError("[AFKLocationsRepository] Failed to fetch afk locations from storage");
                return null;
            }
            SkyblockMod.LOGGER.info("[AFKLocationsRepository] Loaded " + fetchedAFKLocations.getAfkLocations().size() + " afk locations");

            this.afkLocations.addAll(Objects.requireNonNull(fetchedAFKLocations).getAfkLocations());
            return null;
        });
    }

    @Override
    public CompletableFuture<AFKLocation> create(AFKLocation afkLocation) {
        SkyblockMod.LOGGER.info("[AFKLocationsRepository] Creating new afk location " + afkLocation.getId());
        final CompletableFuture<AFKLocationResponse> createdAFKLocationResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().create(this, AFKLocationResponse.class, afkLocation);

        return createdAFKLocationResponse.handle((createdAFKLocations, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[AFKLocationsRepository] Failed to create spawn " + afkLocation.getId());
                return null;
            }

            this.afkLocations.add(createdAFKLocations.getAfkLocation());
            return createdAFKLocations.getAfkLocation();
        });
    }

    @Override
    public CompletableFuture<AFKLocation> update(AFKLocation afkLocation) {
        SkyblockMod.LOGGER.info("[AFKLocationsRepository] Updating afk location id " + afkLocation.getId());
        final Optional<AFKLocation> optionalLocalAFKLocation = this.afkLocations.stream().filter(a -> a.getId() == afkLocation.getId()).findFirst();

        if (!optionalLocalAFKLocation.isPresent()) {
            SkyblockMod.LOGGER.warn("[AFKLocationsRepository] Failed to update afk location id " + afkLocation.getId());
            return null;
        }
        final AFKLocation localAFKLocation = optionalLocalAFKLocation.get();

        final CompletableFuture<AFKLocationResponse> updatedAFKLocationResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().update(this, AFKLocationResponse.class, afkLocation, String.valueOf(localAFKLocation.getId()));

        return updatedAFKLocationResponse.handle((updatedAFKLocation, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[AFKLocationsRepository] Failed to update afk location id " + afkLocation.getId());
                return null;
            }

            this.afkLocations.remove(localAFKLocation);
            this.afkLocations.add(updatedAFKLocation.getAfkLocation());
            return updatedAFKLocation.getAfkLocation();
        });
    }

    @Override
    public CompletableFuture<AFKLocation> delete(AFKLocation afkLocation) {
        SkyblockMod.LOGGER.info("[AFKLocationsRepository] Deleting afk location id " + afkLocation.getId());
        final Optional<AFKLocation> optionalLocalAFKLocation = this.afkLocations.stream().filter(a -> a.getId() == afkLocation.getId()).findFirst();

        if (!optionalLocalAFKLocation.isPresent()) {
            SkyblockMod.LOGGER.warn("[AFKLocationsRepository] Failed to update afk location id " + afkLocation.getId());
            return null;
        }
        final AFKLocation localAFKLocation = optionalLocalAFKLocation.get();

        final CompletableFuture<AFKLocationResponse> deletedAFKLocationResponse = SkyblockMod.getServerManager().getGameplayManager().getServerSyncManager().delete(this, AFKLocationResponse.class, afkLocation, String.valueOf(localAFKLocation.getId()));

        return deletedAFKLocationResponse.handle((deletedAFKLocation, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[AFKLocationsRepository] Failed to delete afk location id " + afkLocation.getId());
                return null;
            }

            this.afkLocations.remove(localAFKLocation);
            return deletedAFKLocation.getAfkLocation();
        });
    }

    public Optional<AFKLocation> getAFKLocationById(String id) {
        return this.afkLocations.stream().filter(a -> Objects.equals(a.getId(), id)).findFirst();
    }

    @Override
    public String getEndpoint() {
        return "afklocations";
    }

    public Set<AFKLocation> getAfkLocations() {
        return afkLocations;
    }

    public ArrayList<String> getAfkLocationsIds() {
        final ArrayList<String> idList = new ArrayList<>();
        for (AFKLocation afkLocation : afkLocations){
            idList.add(afkLocation.getId());
        }
        return idList;
    }
}
