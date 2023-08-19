package fr.summumnetwork.skyblockmod.server.gameplay.azlink;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.azlink.data.AzlinkResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.azlink.data.AzlinkServerData;
import fr.summumnetwork.skyblockmod.server.http.ClientHttpService;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class AzlinkClient extends ClientHttpService {

    private final AzlinkManager azlinkManager;
    private final Gson gson;

    public AzlinkClient(AzlinkManager azlinkManager) {
        this.azlinkManager = azlinkManager;
        this.gson = new Gson();
    }

    public CompletableFuture<String> verifyStatus() {
        return this.performGetRequest(this.getUrl("api/azlink"), this.getCustomHeaders());
    }

    public CompletableFuture<AzlinkResponse> postData(AzlinkServerData data) {
        SkyblockMod.LOGGER.info("REQ: " + this.gson.toJson(data));
        final CompletableFuture<String> asyncResult = this.performPostRequest(this.getUrl("api/azlink"), this.gson.toJson(data), this.getCustomHeaders());

        return asyncResult.thenApply(jsonResult -> {
            SkyblockMod.LOGGER.info(jsonResult);
            return this.gson.fromJson(jsonResult, AzlinkResponse.class);
                })
                .exceptionally(ex -> {
                    SkyblockMod.LOGGER.warn("[AzlinkManager] Unable to post data ", ex);
                    return null;
                });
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
