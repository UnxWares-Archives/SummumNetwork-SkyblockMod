package fr.summumnetwork.skyblockmod.server.gameplay.islands;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.server.sync.server.IRepository;
import fr.summumnetwork.skyblockmod.server.objects.islands.Island;

import java.util.concurrent.CompletableFuture;

public class IslandRepository implements IRepository<Island> {

    @Override
    public CompletableFuture<Void> loadAll() {
        return null;
    }

    @Override
    public CompletableFuture<Island> create(Island island) {
        return null;
    }

    @Override
    public CompletableFuture<Island> update(Island island) {
        return null;
    }

    @Override
    public CompletableFuture<Island> delete(Island island) {
        return null;
    }

    @Override
    public String getEndpoint() {
        return "islands";
    }
}
