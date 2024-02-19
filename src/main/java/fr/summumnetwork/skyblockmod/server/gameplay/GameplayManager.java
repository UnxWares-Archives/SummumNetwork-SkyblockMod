package fr.summumnetwork.skyblockmod.server.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.afklocations.AFKLocationsManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.GameApiManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation.AFKLocationResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation.AFKLocationsArrayResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreaResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreasArrayResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.spawn.SpawnArrayResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.spawn.SpawnResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.players.PlayerProfileResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.server.ServerProfileResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.warps.WarpResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.warps.WarpsArrayResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.server.gameplay.azlink.AzlinkManager;
import fr.summumnetwork.skyblockmod.server.gameplay.clearlag.ClearlagManager;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;
import fr.summumnetwork.skyblockmod.server.gameplay.dimensions.DimensionManager;
import fr.summumnetwork.skyblockmod.server.gameplay.players.PlayerManager;
import fr.summumnetwork.skyblockmod.server.gameplay.spawn.SpawnManager;
import fr.summumnetwork.skyblockmod.server.gameplay.sync.PlayerSyncManager;
import fr.summumnetwork.skyblockmod.server.gameplay.sync.ServerSyncManager;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.MaintenanceManager;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.StaffManager;
import fr.summumnetwork.skyblockmod.server.gameplay.sync.game.GameSyncManager;
import fr.summumnetwork.skyblockmod.server.gameplay.warps.WarpsManager;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import fr.summumnetwork.skyblockmod.server.objects.ServerProfile;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import fr.summumnetwork.skyblockmod.server.objects.players.PlayerProfile;
import fr.summumnetwork.skyblockmod.server.utils.gson.GsonExclude;
import fr.summumnetwork.skyblockmod.server.utils.gson.adapters.AFKLocationGsonAdapter;
import fr.summumnetwork.skyblockmod.server.utils.gson.adapters.AreaGsonAdapter;
import fr.summumnetwork.skyblockmod.server.utils.gson.adapters.SpawnGsonAdapter;
import fr.summumnetwork.skyblockmod.server.utils.gson.adapters.WarpGsonAdapter;
import fr.summumnetwork.skyblockmod.server.utils.gson.adapters.PlayerProfileGsonAdapter;
import net.minecraft.entity.player.ServerPlayerEntity;
import fr.summumnetwork.skyblockmod.server.utils.gson.adapters.*;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.HttpURLConnection;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;

public class GameplayManager {

    private final GameApiManager gameApiManager;
    private final ServerSyncManager serverSyncManager;
    private final PlayerSyncManager playerSyncManager;
    private final AzlinkManager azlinkManager;
    private final CommandManager commandManager;
    private final DimensionManager dimensionManager;
    private final AreaManager areaManager;
    private final SpawnManager spawnManager;
    private final WarpsManager warpsManager;
    private final AFKLocationsManager afkLocationsManager;
    private final ClearlagManager clearlagManager;
    private final Map<ServerPlayerEntity, PlayerManager> playerManagers;
    private final StaffManager staffManager;
    private final MaintenanceManager maintenanceManager;

    private Gson gson;

    public GameplayManager() {
        this.gameApiManager = new GameApiManager(this);
        this.serverSyncManager = new ServerSyncManager(this);
        this.playerSyncManager = new PlayerSyncManager(this);
        this.azlinkManager = new AzlinkManager();
        this.commandManager = new CommandManager();
        this.dimensionManager = new DimensionManager();
        this.areaManager = new AreaManager(this);
        this.spawnManager = new SpawnManager(this);
        this.warpsManager = new WarpsManager(this);
        this.afkLocationsManager = new AFKLocationsManager(this);
        this.clearlagManager = new ClearlagManager();
        this.playerManagers = Maps.newHashMap();
        this.staffManager = new StaffManager();
        this.maintenanceManager = new MaintenanceManager();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[GameplayManager] Initializing Gameplay Manager !");
        this.configureGson();
        this.patchHttpConnectionClass();

        SkyblockMod.LOGGER.info("[GameplayManager] Initializing Gameplay Modules !");
        this.gameApiManager.init();
        this.serverSyncManager.init();
        this.playerSyncManager.init();
        this.azlinkManager.init();
        this.commandManager.init();
        this.dimensionManager.init();
        this.areaManager.init();
        this.spawnManager.init();
        this.warpsManager.init();
        this.afkLocationsManager.init();
        this.clearlagManager.init();

        /* Sync Steps */
        this.serverSyncManager.sync();
    }

    private void configureGson() {
        SkyblockMod.LOGGER.info("[GameplayManager] Configuring Gson !");
        final Instant startTime = Instant.now();
        final GsonBuilder builder = new GsonBuilder();

        builder.registerTypeAdapter(AreasArrayResponse.class, new AreasArrayResponse.TypeAdapter());
        builder.registerTypeAdapter(AreaResponse.class, new AreaResponse.TypeAdapter());
        builder.registerTypeAdapter(Area.class, new AreaGsonAdapter());
        builder.registerTypeAdapter(SpawnArrayResponse.class, new SpawnArrayResponse.TypeAdapter());
        builder.registerTypeAdapter(SpawnResponse.class, new SpawnResponse.TypeAdapter());
        builder.registerTypeAdapter(Spawn.class, new SpawnGsonAdapter());
        builder.registerTypeAdapter(WarpsArrayResponse.class, new WarpsArrayResponse.TypeAdapter());
        builder.registerTypeAdapter(WarpResponse.class, new WarpResponse.TypeAdapter());
        builder.registerTypeAdapter(Warp.class, new WarpGsonAdapter());
        builder.registerTypeAdapter(AFKLocationsArrayResponse.class, new AFKLocationsArrayResponse.TypeAdapter());
        builder.registerTypeAdapter(AFKLocationResponse.class, new AFKLocationResponse.TypeAdapter());
        builder.registerTypeAdapter(AFKLocation.class, new AFKLocationGsonAdapter());
        builder.registerTypeAdapter(PlayerProfile.class, new PlayerProfileGsonAdapter());
        builder.registerTypeAdapter(PlayerProfileResponse.class, new PlayerProfileResponse.TypeAdapter());
        builder.registerTypeAdapter(ServerProfileResponse.class, new ServerProfileResponse.TypeAdapter());
        builder.registerTypeAdapter(ServerProfile.class, new ServerProfileGsonAdapter());

        builder.addSerializationExclusionStrategy(new ExclusionStrategy() {
            @Override
            public boolean shouldSkipField(FieldAttributes f) {
                return f.getAnnotation(GsonExclude.class) != null;
            }

            @Override
            public boolean shouldSkipClass(Class<?> clazz) {
                return false;
            }
        });

        this.gson = builder.create();
        SkyblockMod.LOGGER.info(String.format("[GameplayManager] Gson configured in %sms !", Duration.between(startTime, Instant.now()).toMillis()));
    }

    private void patchHttpConnectionClass() {
        SkyblockMod.LOGGER.info("[GameplayManager] Patching Http class !");
        final Instant startTime = Instant.now();

        try {
            final Field methodsField = HttpURLConnection.class.getDeclaredField("methods");
            methodsField.setAccessible(true);
            Field modifiersFiled = Field.class.getDeclaredField("modifiers");
            modifiersFiled.setAccessible(true);

            modifiersFiled.setInt(methodsField, methodsField.getModifiers() & ~Modifier.FINAL);
            methodsField.set(null, new String[]{"GET", "POST", "HEAD", "OPTIONS", "PUT", "DELETE", "TRACE", "PATCH"});
        } catch (SecurityException | IllegalArgumentException | NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
            this.throwCriticalError("Failed to patch Http Connection class !");
        }

        SkyblockMod.LOGGER.info(String.format("[GameplayManager] Http Connection class patched in %sms !", Duration.between(startTime, Instant.now()).toMillis()));
    }

    public void createPlayerManager(ServerPlayerEntity player) {
        if (this.playerManagers.containsKey(player)) return;

        final PlayerManager playerManager = this.playerSyncManager.getPendingManager(player.getGameProfile());
        if (playerManager == null) {
            player.disconnect();
            return;
        }

        playerManager.init();
        this.playerManagers.put(player, playerManager);

        this.playerSyncManager.removePendingManager(player.getGameProfile());
    }

    public void removePlayerManager(ServerPlayerEntity player) {
        this.playerManagers.remove(player);
    }

    public void shutdown() {
        this.serverSyncManager.shutdown();
        this.azlinkManager.shutdown();
    }

    public void throwCriticalError(String message) {
        SkyblockMod.LOGGER.error(message);
        ServerManager.getServer().close();
        System.exit(1);
        throw new RuntimeException(message);
    }

    public Gson getGson() {
        return gson;
    }

    public GameApiManager getGameApiManager() {
        return gameApiManager;
    }

    public ServerSyncManager getGameSyncManager() {
        return serverSyncManager;
    }

    public PlayerSyncManager getPlayerSyncManager() {
        return playerSyncManager;
    }

    public AzlinkManager getAzlinkManager() {
        return azlinkManager;
    }

    public CommandManager getCommandManager() {
        return commandManager;
    }

    public DimensionManager getDimensionManager() {
        return dimensionManager;
    }

    public AreaManager getAreaManager() {
        return areaManager;
    }

    public SpawnManager getSpawnManager() { return spawnManager; }

    public WarpsManager getWarpsManager() {
        return warpsManager;
    }

    public AFKLocationsManager getAfkLocationsManager(){
        return afkLocationsManager;
    }

    public ClearlagManager getClearlagManager() {
        return clearlagManager;
    }

    public PlayerManager getPlayerManager(ServerPlayerEntity player) {
        return this.playerManagers.get(player);
    }

    public StaffManager getStaffManager() {
        return staffManager;
    }

    public MaintenanceManager getMaintenanceManager() {
        return maintenanceManager;
    }
}
