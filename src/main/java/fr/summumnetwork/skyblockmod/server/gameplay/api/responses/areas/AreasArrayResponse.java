package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class AreasArrayResponse extends GameApiResponse {

    private List<Area> areas;

    public AreasArrayResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public AreasArrayResponse(List<Area> areas) {
        this.areas = areas;
    }

    public List<Area> getAreas() {
        return areas;
    }

    public static class TypeAdapter implements JsonDeserializer<AreasArrayResponse> {

        @Override
        public AreasArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            final Gson gson = SkyblockMod.getServerManager().getGameplayManager().getGson();

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()) {
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")) {
                    return new AreasArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<Area> areas = json.isJsonArray() ? Arrays.asList(gson.fromJson(json, Area[].class)) : Collections.emptyList();

            return new AreasArrayResponse(areas);
        }
    }
}
