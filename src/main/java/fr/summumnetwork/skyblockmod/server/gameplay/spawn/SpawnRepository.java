package fr.summumnetwork.skyblockmod.server.gameplay.spawn;

import com.google.common.collect.Sets;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreaResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreasArrayResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.spawn.SpawnArrayResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.spawn.SpawnResponse;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import fr.summumnetwork.skyblockmod.server.utils.IRepository;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class SpawnRepository implements IRepository<Spawn> {

    private final GameplayManager gameplayManager;
    private final Set<Spawn> spawns;

    public SpawnRepository(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.spawns = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.LOGGER.info("[SpawnRepository] Loading spawns from storage");
        CompletableFuture<SpawnArrayResponse> fetchedSpawnResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().loadAll(this, SpawnArrayResponse.class);

        return fetchedSpawnResponse.handle((fetchedSpawn, throwable) -> {
            if (throwable != null) {
                this.gameplayManager.throwCriticalError("[SpawnRepository] Failed to fetch spawn from storage");
                return null;
            }
            SkyblockMod.LOGGER.info("[SpawnRepository] Loaded " + fetchedSpawn.getSpawns().size() + " spawns");

            this.spawns.addAll(Objects.requireNonNull(fetchedSpawn).getSpawns());
            return null;
        });
    }

    @Override
    public CompletableFuture<Spawn> create(Spawn spawn) {
        SkyblockMod.LOGGER.info("[SpawnRepository] Creating new spawn " + spawn.getId());
        final CompletableFuture<SpawnResponse> createdSpawnResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().create(this, SpawnResponse.class, spawn);

        return createdSpawnResponse.handle((createdSpawn, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[AreaRepository] Failed to create area " + spawn.getId());
                return null;
            }

            this.spawns.add(createdSpawn.getSpawn());
            return createdSpawn.getSpawn();
        });
    }

    @Override
    public CompletableFuture<Spawn> update(Spawn spawn) {
        SkyblockMod.LOGGER.info("[SpawnRepository] Updating spawn id " + spawn.getId());
        final Optional<Spawn> optionalLocalSpawn = this.spawns.stream().filter(a -> a.getId() == spawn.getId()).findFirst();

        if (!optionalLocalSpawn.isPresent()) {
            SkyblockMod.LOGGER.warn("[AreaRepository] Failed to update area id " + spawn.getId());
            return null;
        }
        final Spawn localSpawn = optionalLocalSpawn.get();

        final CompletableFuture<SpawnResponse> updatedSpawnResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().update(this, SpawnResponse.class, spawn, String.valueOf(localSpawn.getId()));

        return updatedSpawnResponse.handle((updatedSpawn, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[SpawnRepository] Failed to update area id " + spawn.getId());
                return null;
            }

            this.spawns.remove(localSpawn);
            this.spawns.add(updatedSpawn.getSpawn());
            return updatedSpawn.getSpawn();
        });
    }

    @Override
    public CompletableFuture<Spawn> delete(Spawn spawn) {
        SkyblockMod.LOGGER.info("[SpawnRepository] Deleting spawn id " + spawn.getId());
        final Optional<Spawn> optionalLocalSpawn = this.spawns.stream().filter(a -> a.getId() == spawn.getId()).findFirst();

        if (!optionalLocalSpawn.isPresent()) {
            SkyblockMod.LOGGER.warn("[AreaRepository] Failed to update area id " + spawn.getId());
            return null;
        }
        final Spawn localSpawn = optionalLocalSpawn.get();

        final CompletableFuture<SpawnResponse> deletedSpawnResponse = SkyblockMod.getServerManager().getGameplayManager().getGameSyncManager().delete(this, SpawnResponse.class, spawn, String.valueOf(localSpawn.getId()));

        return deletedSpawnResponse.handle((deletedSpawn, throwable) -> {
            if (throwable != null) {
                SkyblockMod.LOGGER.info("[SpawnRepository] Failed to delete area id " + spawn.getId());
                return null;
            }

            this.spawns.remove(localSpawn);
            return deletedSpawn.getSpawn();
        });
    }

    @Override
    public String getEndpoint() {
        return "spawns";
    }

    public Set<Spawn> getSpawns() {
        return spawns;
    }

    public Optional<Spawn> getSpawn(){
        return this.spawns.stream().min(Comparator.comparingInt(Spawn::getId));
    }
}
