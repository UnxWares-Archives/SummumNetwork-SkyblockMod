package fr.summumnetwork.skyblockmod.server.objects;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.util.math.vector.Vector2f;

import java.util.UUID;

public class Island {

    private int id;
    private String name;
    private UUID ownerUuid;
    private Vector2f centeredChunkPosition;
    private int islandLevel;
    private float islandXp;
    private int boundsLimitUpgradeLevel;

    public Island(String name, UUID ownerUuid) {
        this.name = name;
        this.ownerUuid = ownerUuid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getOwnerUuid() {
        return ownerUuid;
    }

    public void setOwnerUuid(UUID ownerUuid) {
        this.ownerUuid = ownerUuid;
    }

    public Vector2f getCenteredChunkPosition() {
        return centeredChunkPosition;
    }

    public void setCenteredChunkPosition(Vector2f centeredChunkPosition) {
        this.centeredChunkPosition = centeredChunkPosition;
    }

    public int getIslandLevel() {
        return islandLevel;
    }

    public void setIslandLevel(int islandLevel) {
        this.islandLevel = islandLevel;
    }

    public float getIslandXp() {
        return islandXp;
    }

    public void setIslandXp(float islandXp) {
        this.islandXp = islandXp;
    }

    public int getBoundsLimitUpgradeLevel() {
        return boundsLimitUpgradeLevel;
    }

    public void setBoundsLimitUpgradeLevel(int boundsLimitUpgradeLevel) {
        this.boundsLimitUpgradeLevel = boundsLimitUpgradeLevel;
    }
}
