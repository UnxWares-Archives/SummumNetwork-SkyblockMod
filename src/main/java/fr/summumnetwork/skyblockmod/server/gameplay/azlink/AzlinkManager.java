package fr.summumnetwork.skyblockmod.server.gameplay.azlink;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.config.ServerConfig;
import fr.summumnetwork.skyblockmod.server.http.ServerHttpService;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AzlinkManager {

    private String azUrl;
    private String azKey;
    private ServerHttpService serverHttpService;

    public void init() {
        SkyblockMod.LOGGER.info("[AzlinkManager] Initializing Azuriom Link !");

        final ServerConfig serverConfig = SkyblockMod.getServerManager().getConfigManager().getServerConfig();
        this.azUrl = serverConfig.getAzUrl();
        this.azKey = serverConfig.getAzKey();

        SkyblockMod.LOGGER.info("[AzlinkManager] Starting Web Server");
        this.serverHttpService = new AzlinkServer();
        this.serverHttpService.start(serverConfig.getAzlinkPort(), new AzlinkHandler(this));


    }

    public void fetch() {
        SkyblockMod.LOGGER.info("fetching !!");
    }

    public void shutdown() {
        this.serverHttpService.shutdown();
    }

    public String getAzUrl() {
        return azUrl;
    }

    public String getAzKey() {
        return azKey;
    }
}
