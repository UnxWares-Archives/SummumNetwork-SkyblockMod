package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.enums.ServerFeatures;
import fr.summumnetwork.skyblockmod.server.enums.ServerType;
import fr.summumnetwork.skyblockmod.server.objects.ServerProfile;

import java.lang.reflect.Type;
import java.util.List;

public class ServerProfileGsonAdapter implements JsonSerializer<ServerProfile>, JsonDeserializer<ServerProfile> {

    @Override
    public JsonElement serialize(ServerProfile src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject object = new JsonObject();
        object.addProperty("isMaintenance", src.isMaintenance());
        object.addProperty("serverType", src.getServerType().name());
        object.add("enabledFeatures", new Gson().toJsonTree(src.getEnabledFeatures()));

        return object;
    }

    @Override
    public ServerProfile deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();

        final String id = object.get("id").getAsString();

        final boolean isMaintenance = object.get("isMaintenance").getAsBoolean();
        final ServerType serverType = ServerType.valueOf(object.get("serverType").getAsString());
        final List<ServerFeatures> enabledFeatures = new Gson().fromJson(object.get("enabledFeatures"), new TypeToken<List<ServerFeatures>>(){}.getType());

        return new ServerProfile(id, isMaintenance, serverType, enabledFeatures);
    }
}
