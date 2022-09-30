package fr.summumnetwork.skyblockmod.server.crates;

import fr.summumnetwork.skyblockmod.core.enums.CrateType;
import org.json.JSONObject;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CrateManager {

    private static Map<CrateType, JSONObject> crates = new HashMap<>();

    public static void init() {
        try {
            Map<String, JSONObject> config = CrateConfig.loadConfig();

            for (CrateType type : CrateType.values()) {
                config.forEach((str, json) -> {
                    if (str.equals(type.getId())) crates.put(type, json);
                });
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Map<CrateType, JSONObject> getCrates() {
        return crates;
    }
}
