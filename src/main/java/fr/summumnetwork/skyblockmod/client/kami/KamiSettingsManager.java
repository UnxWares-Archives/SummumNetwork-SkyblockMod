package fr.summumnetwork.skyblockmod.client.kami;

import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Objects;

public class KamiSettingsManager {

    private Gson GSON = new Gson();

    public void saveConfigFile(String id, KamiModuleSettings settings) throws IOException {
        File file = new File("config/kami/" + id + ".kami");

        if (!file.exists()) {
            Files.createDirectory(Paths.get("config/kami"));
            Files.createFile(Paths.get(file.getPath()));
        }

        Files.write(Paths.get(file.getPath()), Collections.singleton(GSON.toJson(settings)), StandardCharsets.UTF_8);
    }

    public KamiModuleSettings loadConfigFile(String id) throws IOException {
        File file = new File("config/kami/" + id + ".kami");

        if (!file.exists()) return Objects.requireNonNull(KamiModulesRegistry.findById(id)).getKamiModule().getDefaultSettings();

        return GSON.fromJson(new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8), KamiModuleSettings.class);
    }
}
