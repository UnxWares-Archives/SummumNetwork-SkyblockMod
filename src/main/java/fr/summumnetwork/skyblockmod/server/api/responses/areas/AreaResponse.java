package fr.summumnetwork.skyblockmod.server.api.responses.areas;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.*;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;

import java.lang.reflect.Type;

public class AreaResponse extends GameApiResponse {

    private Area area;

    public AreaResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public AreaResponse(Area area) {
        this.area = area;
    }

    public Area getArea() {
        return area;
    }

    public static class TypeAdapter implements JsonDeserializer<AreaResponse> {

        @Override
        public AreaResponse deserialize(JsonElement json, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {

            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new AreaResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            return new AreaResponse(ServerManager.getProxy().getGson().fromJson(json, Area.class));
        }
    }
}
