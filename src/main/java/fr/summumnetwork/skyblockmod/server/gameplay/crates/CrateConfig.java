package fr.summumnetwork.skyblockmod.server.gameplay.crates;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CrateConfig {
    private static File config = new File("config/crates.json");
    private static Map<String, JSONObject> crates = new HashMap<>();

    public static Map<String, JSONObject> loadConfig() throws IOException, JSONException {
        if (!config.exists()) {
           Files.createFile(Paths.get(config.getPath()));
           Files.write(Paths.get(config.getPath()), Collections.singleton("{\n" +
                   "  \"exemple\": {\n" +
                   "    \"name\": \"Exemple crate\",\n" +
                   "    \"permission\": \"skyblockmod.crate.exemple.use\",\n" +
                   "    \"loot\": {\n" +
                   "      \"minecraft:exemple\" : {\n" +
                   "        \"name\": \"Exemple\",\n" +
                   "        \"amount\": 2,\n" +
                   "        \"ench\": [\"minecraft:quick_charge;2\"],\n" +
                   "        \"lore\": [\"{\\\"color\\\":\\\"red\\\",\\\"text\\\":\\\"Hello, World!\\\"}\", \"{\\\"color\\\":\\\"red\\\",\\\"text\\\":\\\"Hello, Space!\\\"}\"],\n" +
                   "        \"chance\": 50\n" +
                   "      },\n" +
                   "      \"summumskyblockmod:exemple\" : {\n" +
                   "        \"name\": \"Exemple mod\",\n" +
                   "        \"amount\": 64,\n" +
                   "        \"ench\": [\"minecraft:protection;4\"],\n" +
                   "        \"lore\": [\"{\\\"color\\\":\\\"red\\\",\\\"text\\\":\\\"Hello, World!\\\"}\", \"{\\\"color\\\":\\\"red\\\",\\\"text\\\":\\\"Hello, Space!\\\"}\"],\n" +
                   "        \"chance\": 50\n" +
                   "      }\n" +
                   "    }\n" +
                   "  }\n" +
                   "}"), StandardCharsets.UTF_8);
        }

        JSONObject json = new JSONObject(new String(Files.readAllBytes(config.toPath()), StandardCharsets.UTF_8));

        Iterator<String> keys = json.keys();

        while (keys.hasNext()) {
            String key = keys.next();
            if (json.get(key) instanceof JSONObject) crates.put(key, (JSONObject) json.get(key));
        }
        return crates;
    }
}
