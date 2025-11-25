package fr.summumnetwork.skyblockmod.server.gameplay.spawn;

import com.google.common.collect.Sets;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.sync.server.IRepository;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.api.responses.spawn.SpawnArrayResponse;
import fr.summumnetwork.skyblockmod.server.api.responses.spawn.SpawnResponse;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;

import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class SpawnRepository implements IRepository<Spawn> {

    private final Set<Spawn> spawns;

    public SpawnRepository() {
        this.spawns = Sets.newHashSet();
    }

    @Override
    public CompletableFuture<Void> loadAll() {
        SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Loading spawns from storage");
        CompletableFuture<SpawnArrayResponse> fetchedSpawnResponse = ServerManager.getServerSyncManager().loadAll(this, SpawnArrayResponse.class);

        return fetchedSpawnResponse.handle((fetchedSpawn, throwable) -> {
            if (throwable != null) {
                throw new RuntimeException("[SpawnRepository] Failed to fetch spawn from storage");
            }
            SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Loaded " + fetchedSpawn.getSpawns().size() + " spawns");

            this.spawns.addAll(Objects.requireNonNull(fetchedSpawn).getSpawns());
            return null;
        });
    }

    @Override
    public CompletableFuture<Spawn> create(Spawn spawn) {
        SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Creating new spawn " + spawn.getId());
        final CompletableFuture<SpawnResponse> createdSpawnResponse = ServerManager.getServerSyncManager().create(this, SpawnResponse.class, spawn);

        return createdSpawnResponse.handle((createdSpawn, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Failed to create spawn " + spawn.getId());
                return null;
            }

            this.spawns.add(createdSpawn.getSpawn());
            return createdSpawn.getSpawn();
        });
    }

    @Override
    public CompletableFuture<Spawn> update(Spawn spawn) {
        SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Updating spawn id " + spawn.getId());
        final Optional<Spawn> optionalLocalSpawn = this.spawns.stream().filter(a -> a.getId() == spawn.getId()).findFirst();

        if (!optionalLocalSpawn.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[SpawnRepository] Failed to update spawn id " + spawn.getId());
            return null;
        }
        final Spawn localSpawn = optionalLocalSpawn.get();

        final CompletableFuture<SpawnResponse> updatedSpawnResponse = ServerManager.getServerSyncManager().update(this, SpawnResponse.class, spawn, String.valueOf(localSpawn.getId()));

        return updatedSpawnResponse.handle((updatedSpawn, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Failed to update spawn id " + spawn.getId());
                return null;
            }

            this.spawns.remove(localSpawn);
            this.spawns.add(updatedSpawn.getSpawn());
            return updatedSpawn.getSpawn();
        });
    }

    @Override
    public CompletableFuture<Spawn> delete(Spawn spawn) {
        SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Deleting spawn id " + spawn.getId());
        final Optional<Spawn> optionalLocalSpawn = this.spawns.stream().filter(a -> a.getId() == spawn.getId()).findFirst();

        if (!optionalLocalSpawn.isPresent()) {
            SkyblockMod.getInstance().getLogger().warn("[SpawnRepository] Failed to update spawn id " + spawn.getId());
            return null;
        }
        final Spawn localSpawn = optionalLocalSpawn.get();

        final CompletableFuture<SpawnResponse> deletedSpawnResponse = ServerManager.getServerSyncManager().delete(this, SpawnResponse.class, spawn, String.valueOf(localSpawn.getId()));

        return deletedSpawnResponse.handle((deletedSpawn, throwable) -> {
            if (throwable != null) {
                SkyblockMod.getInstance().getLogger().info("[SpawnRepository] Failed to delete spawn id " + spawn.getId());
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
        return this.spawns.stream().min(Comparator.comparing(Spawn::getId));
    }
}
