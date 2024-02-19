package fr.summumnetwork.skyblockmod.common.enums;

import fr.summumnetwork.skyblockmod.core.network.HandshakeLoginPayloads;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import org.apache.commons.lang3.tuple.Pair;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public enum PlayerSyncState {
    HELLO(0, new TranslationTextComponent("handshake.skyblockmod.player_sync.hello")),
    RETRIEVE(1, new TranslationTextComponent("handshake.skyblockmod.player_sync.retrieving_profile")),
    UPDATE(2, new TranslationTextComponent("handshake.skyblockmod.player_sync.updating_profile")),
    PRIVILEGES(3, new TranslationTextComponent("handshake.skyblockmod.player_sync.checking_privileges")),
    SKYBLOCK_PROFILE(4, new TranslationTextComponent("handshake.skyblockmod.player_sync.retrieving_skyblock_profile")),
    AUTHORIZATION(5, new TranslationTextComponent("handshake.skyblockmod.player_sync.authorizing")),;

    private final int id;
    private final ITextComponent display;

    PlayerSyncState(int id, ITextComponent display) {
        this.id = id;
        this.display = display;
    }

    public int getId() {
        return id;
    }

    public ITextComponent getDisplay() {
        return display;
    }

    public static PlayerSyncState getById(int id) {
        for (PlayerSyncState step : PlayerSyncState.values()) {
            if (step.getId() == id) return step;
        }
        return null;
    }

    public static List<Pair<String, HandshakeLoginPayloads.SPlayerSyncLoginPayload>> generatePayloads(boolean isLocal) {
        return !isLocal ? Arrays.stream(PlayerSyncState.values())
                .map(s -> Pair.of("PlayerSyncState-" + s.getId(), new HandshakeLoginPayloads.SPlayerSyncLoginPayload(s)))
                .collect(Collectors.toList()) : Collections.emptyList();
    }
}
