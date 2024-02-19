package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.server.objects.ServerProfile;

import java.lang.reflect.Type;

public class ServerProfileGsonAdapter implements JsonSerializer<ServerProfile>, JsonDeserializer<ServerProfile> {

    @Override
    public JsonElement serialize(ServerProfile src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject object = new JsonObject();
        object.addProperty("isMaintenance", src.isMaintenance());

        return object;
    }

    @Override
    public ServerProfile deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();

        final String id = object.get("id").getAsString();

        final boolean isMaintenance = object.get("isMaintenance").getAsBoolean();

        return new ServerProfile(id, isMaintenance);
    }
}
