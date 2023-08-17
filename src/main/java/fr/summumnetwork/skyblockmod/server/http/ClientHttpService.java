package fr.summumnetwork.skyblockmod.server.http;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.Validate;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class ClientHttpService {

    private String userAgent;
    private String accessToken;

    private HttpURLConnection createHttpConnection(final URL url) throws IOException {
        final HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(15000);
        connection.setUseCaches(false);
        connection.setRequestProperty("User-Agent", this.userAgent);
        return connection;
    }

    public CompletableFuture<String> performGetRequest(final URL url) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Validate.notNull(url);
                final HttpURLConnection connection = this.createHttpConnection(url);

                if (this.accessToken != null) connection.setRequestProperty("Authorization", "Bearer " + this.accessToken);

                return this.processConnectionResponse(connection);
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        });
    }

    public CompletableFuture<String> performGetRequest(final URL url, Map<String, String> customHeaders) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Validate.notNull(url);
                final HttpURLConnection connection = this.createHttpConnection(url);

                if (this.accessToken != null) connection.setRequestProperty("Authorization", "Bearer " + this.accessToken);

                SkyblockMod.LOGGER.error(this.userAgent);

                if (customHeaders != null) {
                    for (Map.Entry<String, String> entry : customHeaders.entrySet()) {
                        SkyblockMod.LOGGER.info(entry.getKey() + " " + entry.getValue());
                        connection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }

                return this.processConnectionResponse(connection);
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        });
    }

    public CompletableFuture<String> performPostRequest(final URL url, final String postJson) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Validate.notNull(url);
                Validate.notNull(postJson);
                final HttpURLConnection connection = this.createHttpConnection(url);
                final byte[] postJsonBytes = postJson.getBytes(StandardCharsets.UTF_8);

                if (this.accessToken != null) connection.setRequestProperty("Authorization", "Bearer " + this.accessToken);
                connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                connection.setRequestProperty("Content-Length", String.valueOf(postJsonBytes.length));
                connection.setDoOutput(true);

                OutputStream outputStream = connection.getOutputStream();
                IOUtils.write(postJsonBytes, outputStream);
                IOUtils.closeQuietly(outputStream);

                return this.processConnectionResponse(connection);
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        });
    }

    public CompletableFuture<String> performPostRequest(final URL url, final String postJson, Map<String, String> customHeaders) throws IOException {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Validate.notNull(url);
                Validate.notNull(postJson);
                final HttpURLConnection connection = this.createHttpConnection(url);
                final byte[] postJsonBytes = postJson.getBytes(StandardCharsets.UTF_8);

                if (this.accessToken != null) connection.setRequestProperty("Authorization", "Bearer " + this.accessToken);
                connection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                connection.setRequestProperty("Content-Length", String.valueOf(postJsonBytes.length));

                if (customHeaders != null) {
                    for (Map.Entry<String, String> entry : customHeaders.entrySet()) {
                        connection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }

                connection.setDoOutput(true);

                OutputStream outputStream = connection.getOutputStream();
                IOUtils.write(postJsonBytes, outputStream);
                IOUtils.closeQuietly(outputStream);

                return this.processConnectionResponse(connection);
            } catch (IOException e) {
                throw new CompletionException(e);
            }
        });
    }

    private String processConnectionResponse(HttpURLConnection connection) throws IOException {
        try {
            final InputStream inputStream = connection.getInputStream();
            final String result = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
            IOUtils.closeQuietly(inputStream);
            return result;
        } catch (IOException e) {
            InputStream inputStream = connection.getErrorStream();

            if (inputStream == null) {
                SkyblockMod.LOGGER.error("Request failed", e);
                throw e;
            }

            final String result = IOUtils.toString(inputStream, StandardCharsets.UTF_8);
            IOUtils.closeQuietly(inputStream);
            return result;
        }
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
