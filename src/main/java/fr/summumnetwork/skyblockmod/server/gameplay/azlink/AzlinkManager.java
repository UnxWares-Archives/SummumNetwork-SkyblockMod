package fr.summumnetwork.skyblockmod.server.gameplay.azlink;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.config.ServerConfig;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AzlinkManager {

    private final boolean DISABLE_BRIDGE = true;

    private URL azUrl;
    private String azKey;
    private AzlinkServer azlinkServer;
    private AzlinkClient azlinkClient;

    public void init() {
        SkyblockMod.LOGGER.info("[AzlinkManager] Initializing Azuriom Link !");

        final ServerConfig serverConfig = SkyblockMod.getServerManager().getConfigManager().getServerConfig();
        try {
            this.azUrl = new URL(serverConfig.getAzUrl());
        } catch (MalformedURLException e) {
            SkyblockMod.LOGGER.error("[AzlinkManager] Failed to fetch azUrl from server configuration !");
            throw new RuntimeException(e);
        }
        this.azKey = serverConfig.getAzKey();

        SkyblockMod.LOGGER.info("[AzlinkManager] Starting Web Server");
        this.azlinkServer = new AzlinkServer();
        this.azlinkServer.start(serverConfig.getAzlinkPort(), new AzlinkHandler(this));

        this.azlinkClient = new AzlinkClient(this);
        this.azlinkClient.setUserAgent("AzLink java v1.0");
        try {
            this.azlinkClient.verifyStatus();
            SkyblockMod.LOGGER.info("[AzlinkManager] Successfully connected to " + this.azUrl.toString());
        } catch (IOException e) {
            SkyblockMod.LOGGER.error("[AzlinkManager] Unable to verify the website connection: " + this.azUrl.toString());
            throw new RuntimeException(e);
        }
    }

    public void fetch() {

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
