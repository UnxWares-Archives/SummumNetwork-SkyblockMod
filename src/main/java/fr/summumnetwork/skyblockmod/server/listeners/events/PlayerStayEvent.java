package fr.summumnetwork.skyblockmod.server.listeners.events;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.eventbus.api.Event;

public class PlayerStayEvent extends Event {
    private final ServerPlayerEntity player;

    public PlayerStayEvent(ServerPlayerEntity player) {
        this.player = player;
    }

    public ServerPlayerEntity getPlayer() {
        return player;
    }
}
