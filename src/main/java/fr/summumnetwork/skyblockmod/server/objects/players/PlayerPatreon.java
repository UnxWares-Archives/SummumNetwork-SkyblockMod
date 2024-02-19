package fr.summumnetwork.skyblockmod.server.objects.players;

import java.util.Date;

public class PlayerPatreon {

    private final boolean isPatreon;
    private final String type;
    private final Date until;

    public PlayerPatreon(boolean isPatreon, String type, Date until) {
        this.isPatreon = isPatreon;
        this.type = type;
        this.until = until;
    }

    public boolean isPatreon() {
        return isPatreon;
    }

    public String getType() {
        return type;
    }

    public Date getUntil() {
        return until;
    }
}
