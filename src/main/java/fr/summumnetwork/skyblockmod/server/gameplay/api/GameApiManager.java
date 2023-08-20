package fr.summumnetwork.skyblockmod.server.gameplay.api;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.config.ServerConfig;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions.*;
import fr.summumnetwork.skyblockmod.server.gameplay.api.requests.AuthenticationRequest;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.AuthenticationResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.http.ClientHttpService;
import org.apache.commons.lang3.StringUtils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class GameApiManager extends ClientHttpService {

    private final boolean DISABLE_BRIDGE = true;
    private final Gson gson;

    private ServerConfig serverConfig;

    private URL baseUrl;

    public GameApiManager() {
        this.gson = new Gson();
    }

    public void init(GameplayManager gameplayManager) {
        SkyblockMod.LOGGER.info("[GameApiManager] Initializing GameApi bridge");
        this.serverConfig = SkyblockMod.getServerManager().getConfigManager().getServerConfig();
        this.setUserAgent(this.serverConfig.getGameApiUserAgent());

        SkyblockMod.LOGGER.info("[GameApiManager] Defining base url");
        try {
            this.baseUrl = new URL(this.serverConfig.getGameApiUrl());
        } catch (MalformedURLException e) {
            SkyblockMod.LOGGER.error("[GameApiManager] Failed to fetch baseUrl from server configuration !");
            throw new RuntimeException(e);
        }

        if (this.DISABLE_BRIDGE) {
            SkyblockMod.LOGGER.warn("[GameApiManager] The GameAPI Bridge was disabled !");
            return;
        }

        SkyblockMod.LOGGER.info("[GameApiManager] Authenticating server with the GameApi");
        final AuthenticationRequest authRequest = new AuthenticationRequest(this.serverConfig.getApplicationId(), this.serverConfig.getApplicationSecret());
        AuthenticationResponse authResponse = this.makeRequest("/auth/login", authRequest, AuthenticationResponse.class);

        if (authResponse.getError() != null)
            throw new RuntimeException("Failed to authenticate server with GameApi: " + authResponse.getError());

        this.setAccessToken(authResponse.getAccessToken());

        SkyblockMod.LOGGER.info("Server was authenticated !");
    }

    public <T extends GameApiResponse> T makeRequest(final String endpoint, final Object request, final Class<T> responseT) {
        if (this.DISABLE_BRIDGE) {
            SkyblockMod.LOGGER.warn("[GameApiManager] The GameAPI was been DISABLED !");
            SkyblockMod.LOGGER.warn("[GameApiManager] No more requests will be processed !");
            return null;
        }

        try {
            return this.performRequest(endpoint, request, responseT);
        } catch (GameApiException e) {
            SkyblockMod.LOGGER.error("[GameApiManager] The connection to the GameApi was lost !");
            SkyblockMod.LOGGER.error("[GameApiManager] Please make sure to verify GameApi status before restart server");
            throw new RuntimeException(e);
        }
    }

    private <T extends GameApiResponse> T performRequest(final String endpoint, final Object request, final Class<T> responseT) throws GameApiException {
        try {
            final URL url = new URL(this.baseUrl, endpoint);

            final CompletableFuture<String> asyncResult = request == null ? this.performGetRequest(url) :
                    this.performPostRequest(url, this.gson.toJson(request));

            T response = asyncResult.thenApply(jsonResult -> {
                        final T result = this.gson.fromJson(jsonResult, responseT);

                        if (result == null) return null;

                        if (StringUtils.isNotBlank(result.getError())) {
                            switch (result.getError()) {
                                case "Unauthorized":
                                    throw new CompletionException(new GameApiUnauthorizedException(String.valueOf(result.getStatusCode())));
                                case "Forbidden":
                                    throw new CompletionException(new GameApiForbiddenException(String.valueOf(result.getStatusCode())));
                                default:
                                    return result;
                            }
                        }

                        return result;
                    })
                    .exceptionally(ex -> {
                        throw new CompletionException(new GameApiUnavailableException("Failed to contact GameApi Server at " + endpoint));
                    })
                    .join();

            return response;
        } catch (MalformedURLException e) {
            throw new GameApiMalformedUrlException("Malformed GameApi Server url " + this.baseUrl + "/" + endpoint);
        }
    }
}
