package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Map;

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

            return new AreaResponse(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(json, Area.class));
        }
    }
}
