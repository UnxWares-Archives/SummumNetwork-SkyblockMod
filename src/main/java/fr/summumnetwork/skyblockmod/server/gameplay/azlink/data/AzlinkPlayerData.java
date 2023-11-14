package fr.summumnetwork.skyblockmod.server.gameplay.azlink.data;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import java.util.UUID;

public class AzlinkPlayerData {

    private final String name;
    private final UUID uuid;

    public AzlinkPlayerData(String name, UUID uuid) {
        this.name = name;
        this.uuid = uuid;
    }

    public String getName() {
        return this.name;
    }

    public UUID getUuid() {
        return this.uuid;
    }
}

