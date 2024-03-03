package fr.summumnetwork.skyblockmod.server.gameplay.api;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.enums.ServerType;
import fr.summumnetwork.skyblockmod.server.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.server.config.ServerConfig;
import fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions.GameApiException;
import fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions.GameApiForbiddenException;
import fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions.GameApiMalformedUrlException;
import fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions.GameApiUnauthorizedException;
import fr.summumnetwork.skyblockmod.server.gameplay.api.requests.AuthenticationRequest;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.AuthenticationResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.ServerProfileResponse;
import fr.summumnetwork.skyblockmod.server.http.ClientHttpService;
import fr.summumnetwork.skyblockmod.server.objects.ServerProfile;
import org.apache.commons.lang3.StringUtils;

import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Optional;
import java.util.TimeZone;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class GameApiManager extends ClientHttpService {

    private final GameplayManager gameplayManager;
    private final SimpleDateFormat dateFormat;

    private Gson gson;
    private URL baseUrl;
    private ServerProfile serverProfile;

    public GameApiManager(GameplayManager gameplayManager) {
        this.gameplayManager = gameplayManager;

        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        this.dateFormat.setTimeZone(TimeZone.getTimeZone("Europe/Paris"));
    }

    public void init() {
        SkyblockMod.LOGGER.info("[GameApiManager] Initializing GameApi bridge");
        this.gson = this.gameplayManager.getGson();
        final ServerConfig serverConfig = SkyblockMod.getServerManager().getConfigManager().getServerConfig();
        this.setUserAgent(serverConfig.getGameApiUserAgent());

        SkyblockMod.LOGGER.info("[GameApiManager] Defining base url");
        try {
            this.baseUrl = new URL(serverConfig.getGameApiUrl());
        } catch (MalformedURLException e) {
            SkyblockMod.LOGGER.error("[GameApiManager] Failed to fetch baseUrl from server configuration !");
            throw new RuntimeException(e);
        }

        SkyblockMod.LOGGER.info("[GameApiManager] Authenticating server with the GameApi");
        final AuthenticationRequest authRequest = new AuthenticationRequest(serverConfig.getApplicationId(), serverConfig.getApplicationSecret());
        AuthenticationResponse authResponse = this.makeRequest("/auth/login", authRequest, AuthenticationResponse.class);

        if (authResponse.getError() != null)
            throw new RuntimeException("Failed to authenticate server with GameApi: " + authResponse.getError());

        this.setAccessToken(authResponse.getAccessToken());

        SkyblockMod.LOGGER.info("[GameApiManager] Server was authenticated !");

        final Optional<ServerProfile> fetchedServerProfile = this.fetchServerProfile();

        if (!fetchedServerProfile.isPresent()) throw new RuntimeException("Failed to fetch server profile: " + authResponse.getError());

        this.serverProfile = fetchedServerProfile.get();

        SkyblockMod.LOGGER.info("[GameApiManager] Server profile was fetched");

        this.serverProfile.setEnabledFeatures(SkyblockMod.getServerManager().getEnabledFeatures());
        this.serverProfile.setServerType(ServerType.SKYBLOCK);

        final Optional<ServerProfile> updatedServerProfile = this.updateServerProfile(this.serverProfile);

        if (!updatedServerProfile.isPresent()) throw new RuntimeException("Failed to update server profile: " + authResponse.getError());
        this.serverProfile = updatedServerProfile.get();

        SkyblockMod.LOGGER.info("[GameApiManager] Server profile was updated");

        SkyblockMod.LOGGER.info("[GameApiManager] GameApi initialization completed");
    }

    private void checkHealth() {
        SkyblockMod.LOGGER.info("[GameApiManager] Checking game api health");

        final CompletableFuture<String> asyncResult = this.performGetRequest(this.baseUrl);

        asyncResult.thenAccept(jsonResult -> {
            if (StringUtils.isBlank(jsonResult))
               this.gameplayManager.throwCriticalError("Failed to retrieve server manifest from GameApi");
        }).exceptionally(ex -> {
            SkyblockMod.LOGGER.error("[GameApiManager] A critical error was occurred !");
            SkyblockMod.LOGGER.error("[GameApiManager] Please make sure to verify GameApi status before restart server");
            this.gameplayManager.throwCriticalError("Failed to retrieve server manifest from GameApi");
            throw new RuntimeException(ex);
        });
    }

    public <T extends GameApiResponse> T makeRequest(final String endpoint, final Object request, final Class<T> responseT) {
        try {
            return this.performRequest(endpoint, request, responseT, "POST");
        } catch (GameApiException e) {
            SkyblockMod.LOGGER.error("[GameApiManager] A critical error was occurred !");
            SkyblockMod.LOGGER.error("[GameApiManager] Please make sure to verify GameApi status before restart server");
            throw new RuntimeException(e);
        }
    }

    public <T extends GameApiResponse> T makeRequest(final String endpoint, final Object request, final Class<T> responseT, String method) {
        try {
            return this.performRequest(endpoint, request, responseT, method);
        } catch (GameApiException e) {
            SkyblockMod.LOGGER.error("[GameApiManager] A critical error was occurred !");
            SkyblockMod.LOGGER.error("[GameApiManager] Please make sure to verify GameApi status before restart server");
            throw new RuntimeException(e);
        }
    }

    private <T extends GameApiResponse> T performRequest(final String endpoint, final Object request, final Class<T> responseT, String method) throws GameApiException {
        try {
            final URL url = new URL(this.baseUrl, endpoint);

            final CompletableFuture<String> asyncResult = request == null ? this.performGetRequest(url) :
                    this.performBodyRequest(url, this.gson.toJson(request), method);

            return asyncResult.thenApply(jsonResult -> {
                        final T result = this.gson.fromJson(jsonResult, responseT);

                        if (result == null) return null;

                        if (StringUtils.isNotBlank(result.getError())) {
                            switch (result.getError()) {
                                case "Unauthorized":
                                    throw new CompletionException(new GameApiUnauthorizedException(String.valueOf(result.getStatusCode())));
                                case "Forbidden":
                                    throw new CompletionException(new GameApiForbiddenException(String.valueOf(result.getStatusCode())));
                                default:
                                    this.checkHealth();
                                    return result;
                            }
                        }
                        return result;
                    })
                    .exceptionally(ex -> {
                        SkyblockMod.LOGGER.error("[GameApiManager] An error was occurred when trying to request " + endpoint);
                        SkyblockMod.LOGGER.error(ex.getMessage());

                        if (SkyblockMod.DEBUG_MODE) ex.printStackTrace();

                        this.checkHealth();
                        return null;
                    })
                    .join();
        } catch (MalformedURLException e) {
            throw new GameApiMalformedUrlException("Malformed GameApi Server url " + this.baseUrl + "/" + endpoint);
        }
    }

    private Optional<ServerProfile> fetchServerProfile(){
        final ServerProfileResponse serverProfileResponse = this.makeRequest("/game/server/profile", null, ServerProfileResponse.class);

        if(serverProfileResponse == null || serverProfileResponse.getError() != null || serverProfileResponse.getServerProfile() == null){
            return Optional.empty();
        }

        return Optional.ofNullable(serverProfileResponse.getServerProfile());
    }

    public Optional<ServerProfile> updateServerProfile(ServerProfile profile){
        final ServerProfileResponse serverProfileResponse = this.makeRequest("/game/server/profile", profile, ServerProfileResponse.class, "PATCH");

        if(serverProfileResponse == null || serverProfileResponse.getError() != null || serverProfileResponse.getServerProfile() == null){
            return Optional.empty();
        }

        this.serverProfile = serverProfileResponse.getServerProfile();

        return Optional.ofNullable(this.serverProfile);
    }

    public ServerProfile getServerProfile() {
        return serverProfile;
    }

    public SimpleDateFormat getDateFormat() {
        return dateFormat;
    }
}
