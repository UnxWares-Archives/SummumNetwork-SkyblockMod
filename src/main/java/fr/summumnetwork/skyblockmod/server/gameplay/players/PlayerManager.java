package fr.summumnetwork.skyblockmod.server.gameplay.players;

import com.mojang.authlib.GameProfile;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.objects.players.PlayerProfile;

public class PlayerManager {

    private final GameProfile gameProfile;
    private final PlayerProfile playerProfile;

    public PlayerManager(GameProfile gameProfile, PlayerProfile playerProfile) {
        this.gameProfile = gameProfile;
        this.playerProfile = playerProfile;
    }

    public void init() {
        SkyblockMod.getInstance().getLogger().info("[PlayerManager] Initializing Player Manager for " + this.gameProfile.getId() + " !");
    }
}
