package fr.summumnetwork.skyblockmod.server.gameplay.sync;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.mojang.authlib.GameProfile;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.enums.PlayerSyncState;
import fr.summumnetwork.skyblockmod.core.network.HandshakeLoginPayloads;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.players.PlayerProfileResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.players.PlayerManager;
import fr.summumnetwork.skyblockmod.core.network.handlers.ServerHandshakeHandler;
import fr.summumnetwork.skyblockmod.server.objects.players.PlayerProfile;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.INetHandler;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.login.ServerLoginNetHandler;
import net.minecraft.network.login.server.SDisconnectLoginPacket;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.fml.loading.FMLLoader;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;
import org.apache.commons.lang3.tuple.Pair;

import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class PlayerSyncManager {

    private static final String PLAYERS_ENDPOINT = "/game/players/%s";

    private final GameplayManager gameplayManager;
    private final Map<NetworkManager, GameProfile> gameProfiles;
    private final Map<GameProfile, PlayerProfile> playerProfiles;
    private final Map<NetworkManager, PlayerSyncState> syncStates;
    private final Map<GameProfile, PlayerManager> pendingManagers;

    private ExecutorService executorService;

    public PlayerSyncManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;
        this.gameProfiles = Collections.synchronizedMap(Maps.newHashMap());
        this.playerProfiles = Collections.synchronizedMap(Maps.newHashMap());
        this.syncStates = Collections.synchronizedMap(Maps.newHashMap());
        this.pendingManagers = Collections.synchronizedMap(Maps.newHashMap());
    }

    public void init() {
        SkyblockMod.LOGGER.info("[PlayerSyncManager] Initializing PlayerSyncManager !");

        final BasicThreadFactory factory = new BasicThreadFactory.Builder()
                .namingPattern("SummumNetwork-PlayerSyncService-%d")
                .priority(Thread.MAX_PRIORITY)
                .build();

        this.executorService = Executors.newFixedThreadPool(2, factory);
    }

    public void handleHello(NetworkManager manager, int packetId) {
        final Optional<GameProfile> optionalGameProfile = this.getGameProfile(manager);

        if (!optionalGameProfile.isPresent() || optionalGameProfile.get().getId().toString().isEmpty()) {
            this.disconnect(manager, new TranslationTextComponent("handshake.skyblockmod.invalid_state"));
            return;
        }
        final GameProfile profile = optionalGameProfile.get();

        // Verify if the player is in sync
        if (this.gameProfiles.containsKey(manager)) {
            this.disconnect(manager, profile, new TranslationTextComponent("handshake.skyblockmod.player.sync.in_progress"));
            return;
        }
        this.gameProfiles.put(manager, profile);
        this.syncStates.put(manager, PlayerSyncState.HELLO);

        SkyblockMod.LOGGER.info("[PlayerSyncManager] Starting connection logic for player " + profile.getId());

        ServerHandshakeHandler.sendServerToClientLoginPacket(manager, packetId);
    }

    public void handleRetrievingProfile(NetworkManager manager, int packetPosition) {
        final GameProfile profile = this.gameProfiles.get(manager);

        if (this.playerProfiles.containsKey(profile) || this.syncStates.get(manager) == PlayerSyncState.RETRIEVE) {
            return;
        }
        this.syncStates.replace(manager, PlayerSyncState.RETRIEVE);

        SkyblockMod.LOGGER.info("[PlayerSyncManager] Retrieving profile for player " + profile.getId());

        final CompletableFuture<PlayerProfile> retrievedProfileFuture = CompletableFuture.supplyAsync(() -> {
            try {
                final PlayerProfileResponse response = this.gameplayManager.getGameApiManager().makeRequest(String.format(PLAYERS_ENDPOINT, profile.getId()), null, PlayerProfileResponse.class);

                if (response == null || response.getError() != null || response.getPlayerProfile() == null) {
                    throw new Exception();
                }

                return response.getPlayerProfile();
            } catch (Exception e) {
                throw new CompletionException(e);
            }
        }, this.executorService);

        retrievedProfileFuture.thenAcceptAsync(playerProfile -> {
            this.playerProfiles.put(profile, playerProfile);
            SkyblockMod.LOGGER.info("[PlayerSyncManager] Synced data for player " + profile.getId());

            ServerHandshakeHandler.sendServerToClientLoginPacket(manager, packetPosition);
        }, this.executorService).exceptionally((ex) -> {
            SkyblockMod.LOGGER.error("[PlayerSyncManager] Error while retrieving profile for player " + profile.getId(), ex);
            this.disconnect(manager, profile, new TranslationTextComponent("handshake.skyblockmod.player.sync.error"));
            return null;
        });
    }

    public void handleUpdatingProfile(NetworkManager manager, int packetPosition) {
        final GameProfile profile = this.gameProfiles.get(manager);

        if (!this.playerProfiles.containsKey(profile) || this.syncStates.get(manager) == PlayerSyncState.UPDATE) {
            return;
        }
        this.syncStates.replace(manager, PlayerSyncState.UPDATE);

        SkyblockMod.LOGGER.info("[PlayerSyncManager] Updating profile for player " + profile.getId());

        final CompletableFuture<PlayerProfile> updatedProfileFuture = CompletableFuture.supplyAsync(() -> {
            try {
                final PlayerProfile playerProfile = this.playerProfiles.get(profile);

                playerProfile.setName(profile.getName());
                playerProfile.setLastLogin(new Date(System.currentTimeMillis()));

                final PlayerProfileResponse response = this.gameplayManager.getGameApiManager().makeRequest(String.format(PLAYERS_ENDPOINT, profile.getId()), playerProfile, PlayerProfileResponse.class, "PATCH");

                System.out.println(new Gson().toJson(response));
                if (response == null || response.getError() != null || response.getPlayerProfile() == null) {
                    throw new Exception();
                }

                return response.getPlayerProfile();
            } catch (Exception e) {
                throw new CompletionException(e);
            }
        }, this.executorService);

        updatedProfileFuture.thenAcceptAsync(playerProfile -> {
            this.playerProfiles.replace(profile, playerProfile);
            SkyblockMod.LOGGER.info("[PlayerSyncManager] Updated data for player " + profile.getId());

            ServerHandshakeHandler.sendServerToClientLoginPacket(manager, packetPosition);
        }, this.executorService).exceptionally((ex) -> {
            SkyblockMod.LOGGER.error("[PlayerSyncManager] Error while updating profile for player " + profile.getId(), ex);
            this.disconnect(manager, profile, new TranslationTextComponent("handshake.skyblockmod.player.sync.error"));
            return null;
        });
   }

   public void handlePrivilegesValidation(NetworkManager manager, int packetPosition) {
       final GameProfile profile = this.gameProfiles.get(manager);

       if (!this.playerProfiles.containsKey(profile) || this.syncStates.get(manager) == PlayerSyncState.PRIVILEGES) {
           return;
       }
       this.syncStates.replace(manager, PlayerSyncState.PRIVILEGES);

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Validating privileges for player " + profile.getId());

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Successfully validated privileges for player " + profile.getId());
       ServerHandshakeHandler.sendServerToClientLoginPacket(manager, packetPosition);
   }

   public void handleRetrievingSkyblockProfile(NetworkManager manager, int packetPosition) {
       final GameProfile profile = this.gameProfiles.get(manager);

       if (!this.playerProfiles.containsKey(profile) || this.syncStates.get(manager) == PlayerSyncState.SKYBLOCK_PROFILE) {
           return;
       }
       this.syncStates.replace(manager, PlayerSyncState.SKYBLOCK_PROFILE);

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Retrieving skyblock profile for player " + profile.getId());

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Successfully retrieved skyblock profile for player " + profile.getId());
       ServerHandshakeHandler.sendServerToClientLoginPacket(manager, packetPosition);
   }

   public void handleAuthorization(NetworkManager manager, int packetPosition) {
       final GameProfile profile = this.gameProfiles.get(manager);

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Entering in the final phase for player " + profile.getId());

       if (!this.playerProfiles.containsKey(profile) || this.syncStates.get(manager) == PlayerSyncState.AUTHORIZATION) {
           return;
       }
       this.syncStates.replace(manager, PlayerSyncState.AUTHORIZATION);

       final PlayerProfile playerProfile = this.playerProfiles.get(profile);

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Creating PlayerManager for player " + profile.getId());

       this.pendingManagers.put(profile, new PlayerManager(profile, playerProfile));

       this.gameProfiles.remove(manager);
       this.playerProfiles.remove(profile);

       SkyblockMod.LOGGER.info("[PlayerSyncManager] Finished connection logic for player " + profile.getId());
       ServerHandshakeHandler.sendServerToClientLoginPacket(manager, packetPosition);
       this.syncStates.remove(manager);
   }

    private void disconnect(NetworkManager manager, ITextComponent reason) {
        this.gameProfiles.remove(manager);
        this.syncStates.remove(manager);

        manager.sendPacket(new SDisconnectLoginPacket(reason));
        manager.closeChannel(reason);
    }

    private void disconnect(NetworkManager manager, GameProfile profile, ITextComponent reason) {
        this.playerProfiles.remove(profile);
        this.pendingManagers.remove(profile);

        this.disconnect(manager, reason);
    }

    private Optional<GameProfile> getGameProfile(NetworkManager manager) {
        final INetHandler packetListener = manager.getNetHandler();

        if (!(packetListener instanceof ServerLoginNetHandler)) {
            this.disconnect(manager, new TranslationTextComponent("handshake.skyblockmod.invalid_state"));
            return Optional.empty();
        }

        try {
            final ServerLoginNetHandler serverLoginNetHandler = (ServerLoginNetHandler) packetListener;

            final Field privateGameProfile = ServerLoginNetHandler.class.getDeclaredField(FMLLoader.isProduction() ? "field_147337_i" : "loginGameProfile");
            privateGameProfile.setAccessible(true);

            final GameProfile gameProfile = (GameProfile) privateGameProfile.get(serverLoginNetHandler);

            if (SkyblockMod.DEBUG_MODE && !ServerManager.getServer().isServerInOnlineMode() && !gameProfile.isComplete()) {
                SkyblockMod.LOGGER.warn("[ServerHandshakeHandler] Using default Game Profile for player " + gameProfile.getName());
                return Optional.of(new GameProfile(PlayerEntity.getOfflineUUID(gameProfile.getName()), gameProfile.getName()));
            }

            return Optional.of(gameProfile);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            SkyblockMod.LOGGER.error("[ServerHandshakeHandler] Could not get gameProfile");
            this.disconnect(manager, new TranslationTextComponent("handshake.skyblockmod.invalid_state"));
            throw new RuntimeException(e);
        }
    }

    public PlayerManager getPendingManager(GameProfile profile) {
        return this.pendingManagers.get(profile);
    }

    public void removePendingManager(GameProfile profile) {
        this.pendingManagers.remove(profile);
    }
}
