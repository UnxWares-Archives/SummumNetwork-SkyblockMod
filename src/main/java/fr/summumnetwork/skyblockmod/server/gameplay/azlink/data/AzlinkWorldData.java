package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AzlinkWorldData {

    private final double tps;
    private final int chunks;
    private final int entities;

    public AzlinkWorldData(double tps, int chunks, int entities) {
        this.tps = tps;
        this.chunks = chunks;
        this.entities = entities;
    }

    public double getTps() {
        return this.tps;
    }

    public int getChunks() {
        return this.chunks;
    }

    public int getEntities() {
        return this.entities;
    }
}

