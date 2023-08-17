package fr.summumnetwork.skyblockmod.server.gameplay.azlink;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.http.ClientHttpService;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class AzlinkClient extends ClientHttpService {

    private final AzlinkManager azlinkManager;

    public AzlinkClient(AzlinkManager azlinkManager) {
        this.azlinkManager = azlinkManager;
    }

    public CompletableFuture<String> verifyStatus() {
        return this.performGetRequest(this.getUrl("api/azlink"), this.getCustomHeaders());
    }

    private Map<String, String> getCustomHeaders() {
        Map<String, String> headers = Maps.newHashMap();
        headers.put("Azuriom-Link-Token", this.azlinkManager.getAzKey());
        return headers;
    }

    private URL getUrl(String endpoint) {
        try {
            return new URL(this.azlinkManager.getAzUrl() + endpoint);
        } catch (MalformedURLException e) {
            SkyblockMod.LOGGER.error("[AzlinkManager] Malformed url: " + this.azlinkManager.getAzUrl() + "/" + endpoint);
            throw new RuntimeException(e);

        }
    }
}
