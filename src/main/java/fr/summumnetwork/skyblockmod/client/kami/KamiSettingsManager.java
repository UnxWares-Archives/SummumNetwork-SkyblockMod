package fr.summumnetwork.skyblockmod.client.kami;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import fr.summumnetwork.skyblockmod.SkyblockMod;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Objects;

public class KamiSettingsManager {

    private final Gson GSON = new Gson();
    private final Path configDirectory = Paths.get("config/kami");

    public void saveConfigFile(String id, KamiModuleSettings settings) throws IOException {
        File file = new File("config/kami/" + id + ".kami");

        if (!file.exists()) {
            if (!Files.exists(configDirectory)) Files.createDirectory(configDirectory);
            Files.createFile(Paths.get(file.getPath()));
        }

        Files.write(Paths.get(file.getPath()), Collections.singleton(GSON.toJson(settings)), StandardCharsets.UTF_8);
    }

    public KamiModuleSettings loadConfigFile(String id) throws IOException {
        File file = new File("config/kami/" + id + ".kami");

        if (!file.exists()) return Objects.requireNonNull(KamiModulesRegistry.findById(id)).getKamiModule().getDefaultSettings();

        try {
            return GSON.fromJson(new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8), KamiModuleSettings.class);
        } catch (JsonSyntaxException e) {
            return Objects.requireNonNull(KamiModulesRegistry.findById(id)).getKamiModule().getDefaultSettings();
        }

    }
}
