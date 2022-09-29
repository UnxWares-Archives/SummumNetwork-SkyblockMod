package fr.summumnetwork.skyblockmod.server.crates;

import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CrateConfig {
    private static File config = new File("config/crates.json");
    private static Map<String, JSONObject> crates = new HashMap<>();

    public static Map<String, JSONObject> loadConfig() throws IOException {
        if (!config.exists()) Files.createFile(Paths.get(config.getPath()));

        JSONObject json = new JSONObject(new String(Files.readAllBytes(config.toPath()), StandardCharsets.UTF_8));

        Iterator<String> keys = json.keys();

        while (keys.hasNext()) {
            String key = keys.next();
            if (json.get(key) instanceof JSONObject) crates.put(key, (JSONObject) json.get(key));
        }
        return crates;
    }
}
