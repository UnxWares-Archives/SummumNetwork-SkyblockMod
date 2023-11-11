package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.server.objects.PlayerData;

import java.lang.reflect.Type;

public class PlayerDataGsonAdapter implements JsonSerializer<PlayerData>, JsonDeserializer<PlayerData> {
    @Override
    public JsonElement serialize(PlayerData src, Type typeOfSrc, JsonSerializationContext context) {
        final JsonObject object = new JsonObject();

        object.addProperty("id", src.getId());
        object.addProperty("uuid", src.getUuid());

        return object;
    }

    @Override
    public PlayerData deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();

        final int id = object.get("id").getAsInt();
        final String uuid = object.get("uuid").getAsString();

        return new PlayerData(id, uuid);
    }
}
