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
    private final float spawnYaw;
    private final float spawnPitch;

    public DimensionInfo() {
        this.name = "dimension_name";
        this.spawnX = 0.0d;
        this.spawnY = 0.0d;
        this.spawnZ = 0.0d;
        this.spawnYaw = 0.0f;
        this.spawnPitch = 0.0f;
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

    public float getSpawnYaw() {
        return spawnYaw;
    }

    public float getSpawnPitch() {
        return spawnPitch;
    }
}
