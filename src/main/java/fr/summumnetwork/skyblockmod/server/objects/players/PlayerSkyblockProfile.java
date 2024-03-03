package fr.summumnetwork.skyblockmod.server.objects.players;

import fr.summumnetwork.skyblockmod.server.objects.islands.Island;

public class PlayerSkyblockProfile {

    private final String id;
    private final PlayerProfile owner;
    private Island Island;

    public PlayerSkyblockProfile(String id, PlayerProfile owner) {
        this.id = id;
        this.owner = owner;
    }

    public PlayerProfile getOwner() {
        return owner;
    }
}
