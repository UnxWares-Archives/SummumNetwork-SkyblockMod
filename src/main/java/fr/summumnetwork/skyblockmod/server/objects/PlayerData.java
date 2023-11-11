package fr.summumnetwork.skyblockmod.server.objects;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class PlayerData {

    private final int id;
    private final String uuid;

    public PlayerData(int id, String uuid) {
        this.id = id;
        this.uuid = uuid;
    }

    public int getId() {
        return id;
    }

    public String getUuid() {
        return uuid;
    }
}
