package fr.summumnetwork.skyblockmod.server.config;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.ServerManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ConfigManager {

    private final Path configPath = Paths.get("server_configuration.json");
    private final Gson gson;

    private ServerConfig serverConfig;

    public ConfigManager() {
        this.gson = new Gson();
    }

    public void loadServerConfig() {
        if (!Files.exists(this.configPath)) this.generateDefaultConfig();

        try {

            final String configJson = new String(Files.readAllBytes(this.configPath));
            this.serverConfig = this.gson.fromJson(configJson, ServerConfig.class);
        } catch (IOException e) {
            SkyblockMod.LOGGER.error("[ConfigManager] Failed to read configuration file. Please delete the file or check its integrity !");
            throw new RuntimeException(e);
        }

        if (this.serverConfig != null) return;

        SkyblockMod.LOGGER.error("[ConfigManager] The configuration file structure doesn't match. Please delete the file or check its integrity !");
        ServerManager.getServer().close();
    }

    private void generateDefaultConfig() {
        try {
            Files.createFile(this.configPath);

            final byte[] defaultConfigBytes = this.gson.toJson(new ServerConfig(), ServerConfig.class).getBytes();

            Files.write(this.configPath, defaultConfigBytes);

            SkyblockMod.LOGGER.warn("******************** [ConfigManager] ********************");
            SkyblockMod.LOGGER.warn("* The default configuration file as been created at /" + this.configPath);
            SkyblockMod.LOGGER.warn("*");
            SkyblockMod.LOGGER.warn("* Please make sure to fill in the configuration file carefully before restarting the server !");
            SkyblockMod.LOGGER.warn("*********************************************************");

            ServerManager.getServer().close();
        } catch (IOException e) {
            SkyblockMod.LOGGER.error("[ConfigManager] Failed to generate default configuration file: " + this.configPath);
            throw new RuntimeException(e);
        }
    }

    public ServerConfig getServerConfig() {
        return serverConfig;
    }
}
