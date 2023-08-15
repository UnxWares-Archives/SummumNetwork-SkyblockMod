package fr.summumnetwork.skyblockmod.server.gameplay.dimensions;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class DimensionInfo {

    private final String name;
    private final double spawnX;
    private final double spawnY;
    private final double spawnZ;

    public DimensionInfo(String name, double spawnX, double spawnY, double spawnZ) {
        this.name = name;
        this.spawnX = spawnX;
        this.spawnY = spawnY;
        this.spawnZ = spawnZ;
    }

    public DimensionInfo() {
        this.name = "dimension_name";
        this.spawnX = 0.0d;
        this.spawnY = 0.0d;
        this.spawnZ = 0.0d;
    }

    public String getName() {
        return name;
    }

    public double getSpawnX() {
        return spawnX;
    }

    public double getSpawnY() {
        return spawnY;
    }

    public double getSpawnZ() {
        return spawnZ;
    }
}
