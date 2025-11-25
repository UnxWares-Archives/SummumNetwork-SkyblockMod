package fr.summumnetwork.skyblockmod.server.gameplay.azlink;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Streams;
import fr.summumnetwork.basemod.api.manager.CommonManager;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.config.ServerConfig;
import fr.summumnetwork.basemod.server.utils.SystemUtils;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.ServerProxy;
import fr.summumnetwork.skyblockmod.server.gameplay.azlink.data.*;
import net.minecraft.entity.player.ServerPlayerEntity;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AzlinkManager {

    private final boolean DISABLE_BRIDGE = true;
    private final Map<String, AzlinkResponse.AzlinkUserInfo> users;

    private URL azUrl;
    private String azKey;
    private AzlinkServer azlinkServer;
    private AzlinkClient azlinkClient;
    private Instant lastFetch;
    private Instant lastFullDataFetch;

    public AzlinkManager() {
        this.users = Maps.newConcurrentMap();
    }

    public void init() {
        SkyblockMod.getInstance().getLogger().info("[AzlinkManager] Initializing Azuriom Link !");

        if (this.DISABLE_BRIDGE) return;

        final ServerConfig serverConfig = ServerManager.getProxy().getServerConfig();
        try {
            this.azUrl = new URL(serverConfig.getAzUrl());
        } catch (MalformedURLException e) {
            SkyblockMod.getInstance().getLogger().error("[AzlinkManager] Failed to fetch azUrl from server configuration !");
            throw new RuntimeException(e);
        }
        this.azKey = serverConfig.getAzKey();

        SkyblockMod.getInstance().getLogger().info("[AzlinkManager] Starting Web Server");
        this.azlinkServer = new AzlinkServer();
        this.azlinkServer.start(serverConfig.getAzlinkPort(), new AzlinkHandler(this));

        SkyblockMod.getInstance().getLogger().info("[AzlinkManager] Setting fetch task");
        this.lastFetch = Instant.MIN;
        this.lastFullDataFetch = Instant.MIN;
        final LocalDateTime start = LocalDateTime.now()
                .truncatedTo(ChronoUnit.MINUTES)
                .plusMinutes(1)
                .plusSeconds(1 + (long) (Math.random() * 30));
        final long startDelay = Duration.between(LocalDateTime.now(), start).toMillis();
        CommonManager.getSchedulerManager().scheduleNewDelayedTask(startDelay, () ->
                CommonManager.getSchedulerManager().scheduleNewIntervalTask(TimeUnit.MINUTES.toMillis(1), this::fetch));

        /* Setting Http Client */
        this.azlinkClient = new AzlinkClient(this);
        this.azlinkClient.setUserAgent("AzLink java v1.0");

        this.azlinkClient.verifyStatus()
                .thenRun(() -> SkyblockMod.getInstance().getLogger().info("[AzlinkManager] Successfully connected to " + this.azUrl))
                .exceptionally(ex -> {
                    SkyblockMod.getInstance().getLogger().error("[AzlinkManager] Unable to connect to website: " + ex.getMessage());
                    return null;
                });
    }

    public void fetch() {
        final Instant now = Instant.now();

        if (this.lastFetch.isAfter(now.minusSeconds(5))) {
            CompletableFuture.completedFuture(null);
            return;
        }

        this.lastFetch = now;
        final LocalDateTime currentTime = LocalDateTime.now();
        final boolean sendFullData = currentTime.getMinute() % 15 == 0 && this.lastFullDataFetch.isBefore(now.minusSeconds(60));

        CompletableFuture.supplyAsync(() -> this.getServerData(sendFullData))
                .thenComposeAsync(this.azlinkClient::postData)
                .thenAcceptAsync(res -> {
                    if (res == null) return;

                    if (res.getUsers() != null) {
                        for (AzlinkResponse.AzlinkUserInfo user : res.getUsers()) {
                            this.users.put(user.getName(), user);
                        }
                    }

                    if (res.getCommands().isEmpty()) return;

                    this.dispatchCommands(res.getCommands());

                    if (sendFullData) this.lastFullDataFetch = Instant.now();
                });
    }

    private void dispatchCommands(Map<String, List<String>> commands) {
        for (Map.Entry<String, List<String>> entry : commands.entrySet()) {
            final String playerName = entry.getKey();
            final ServerPlayerEntity player = ServerProxy.getServer().getPlayerList().getPlayerByName(playerName);

            for (String command : entry.getValue()) {
                ServerProxy.getServer().getCommands().performCommand(ServerProxy.getServer().createCommandSourceStack(),
                        command.replace("{player}", playerName)
                        .replace("{uuid}", player != null ? player.getUUID().toString() : "?"));
            }
        }
    }

    public CompletableFuture<AzlinkResponse.AzlinkUserInfo> editUserMoney(AzlinkResponse.AzlinkUserInfo user,
                                                                          AzlinkEditMoneyResult.MoneyAction action, double amount) {
        return this.azlinkClient.editMoney(user, action, amount)
                .thenApply(result -> {
                    user.setMoney(result.getNewBalance());
                    return user;
                });
    }

    public Optional<AzlinkResponse.AzlinkUserInfo> getUserByName(String name) {
       return Optional.of(this.users.get(name));
    }

    private AzlinkServerData getServerData(boolean fullData) {
        List<AzlinkPlayerData> players = Lists.newArrayList();
        ServerProxy.getServer().getPlayerList().getPlayers()
                .forEach(player -> players.add(new AzlinkPlayerData(player.getName().getString(), player.getUUID())));
        final int maxPlayers = ServerProxy.getServer().getMaxPlayers();
        final double cpuUsage = SystemUtils.getCpuUsage();

        final String version = ServerProxy.getServer().getServerVersion();
        final AzlinkSystemData system = fullData ? new AzlinkSystemData(SystemUtils.getMemoryUsage(), cpuUsage) : null;
        //TODO PUT REAL TPS HERE
        final AzlinkWorldData world = fullData ? new AzlinkWorldData(20, Streams.stream(ServerProxy.getServer().getAllLevels())
                .mapToInt(w -> w.getChunkSource().getLoadedChunksCount())
                .sum(), Streams.stream(ServerProxy.getServer().getAllLevels())
                .mapToInt(w -> Iterables.size(w.getAllEntities()))
                .sum()) : null;
        final AzlinkPlatformData data = new AzlinkPlatformData(
                AzlinkPlatformData.AzlinkPlatformType.FORGE,
                new AzlinkPlatformData.AzlinkPlatformInfo(AzlinkPlatformData.AzlinkPlatformType.FORGE.getName(),
                        ServerProxy.getServer().getServerVersion()));
        return new AzlinkServerData(data, version, players, maxPlayers, system, world, fullData);
    }

    public void shutdown() {
        this.azlinkServer.shutdown();
    }

    public URL getAzUrl() {
        return azUrl;
    }

    public String getAzKey() {
        return azKey;
    }
}
