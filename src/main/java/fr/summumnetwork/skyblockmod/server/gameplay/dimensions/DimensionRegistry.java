package fr.summumnetwork.skyblockmod.server.gameplay.dimensions;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.world.server.ServerWorld;

public enum DimensionRegistry {

    ISLANDS("islands"),
    FARM("farm"),
    MINE("mine"),
    AFK("afk"),
    ARENA("arena"),
    ;

    private final String name;

    DimensionRegistry(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ServerWorld getWorld() {
        return SkyblockMod.getServerManager().getGameplayManager().getDimensionManager().getWorldByName(this.name);
    }
}
