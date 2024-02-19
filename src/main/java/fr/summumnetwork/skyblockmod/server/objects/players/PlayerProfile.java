package fr.summumnetwork.skyblockmod.server.objects.players;

import java.util.Date;

public class PlayerProfile {

    private final String id;
    private String name;
    private final boolean banned;
    private final Date bannedUntil;
    private final int bansAmount;
    private Date lastLogin;
    private final PlayerPatreon patreon;
    //TODO: Skyblock Profile
    private final Date createdAt;

    public PlayerProfile(String id, String name, boolean banned, Date bannedUntil, int bansAmount, Date lastLogin, PlayerPatreon patreon, Date createdAt) {
        this.id = id;
        this.name = name;
        this.banned = banned;
        this.bannedUntil = bannedUntil;
        this.bansAmount = bansAmount;
        this.lastLogin = lastLogin;
        this.patreon = patreon;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isBanned() {
        return banned;
    }

    public Date getBannedUntil() {
        return bannedUntil;
    }

    public int getBansAmount() {
        return bansAmount;
    }

    public Date getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Date lastLogin) {
        this.lastLogin = lastLogin;
    }

    public PlayerPatreon getPatreon() {
        return patreon;
    }

    public Date getCreatedAt() {
        return createdAt;
    }
}
