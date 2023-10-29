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
            final Gson gson = SkyblockMod.getServerManager().getGameplayManager().getGson();

            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new AreaResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            try {
                final int id = object.get("id").getAsInt();
                final String name = object.get("name").getAsString();
                final int priority = object.get("priority").getAsInt();
                final int time = object.get("time").getAsInt();
                final boolean overrideTime = object.get("overrideTime").getAsBoolean();
                final WeatherType weather = WeatherType.valueOf(object.get("weather").getAsString());
                final boolean overrideWeather = object.get("overrideWeather").getAsBoolean();

                final JsonObject flagsObject = object.get("flags").getAsJsonObject();
                final Map<AreaFlag, Boolean> flags = Maps.newHashMap();

                for (Map.Entry<String, JsonElement> entry : flagsObject.entrySet()) {
                    flags.put(AreaFlag.valueOf(entry.getKey()), entry.getValue().getAsBoolean());
                }

                final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
                final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

                final JsonObject aPositionObject = object.get("aPosition").getAsJsonObject();
                final Vector3d aPosition = new Vector3d(aPositionObject.get("x").getAsDouble(), aPositionObject.get("y").getAsDouble(), aPositionObject.get("z").getAsDouble());

                final JsonObject bPositionObject = object.get("bPosition").getAsJsonObject();
                final Vector3d bPosition = new Vector3d(bPositionObject.get("x").getAsDouble(), bPositionObject.get("y").getAsDouble(), bPositionObject.get("z").getAsDouble());

                return new AreaResponse(new Area(id, name, priority, time, overrideTime, weather, overrideWeather, flags, dimension, aPosition, bPosition));
            } catch (Exception e) {
                SkyblockMod.LOGGER.error("[AreaResponse] Error while deserializing AreaResponse", e);
                return null;
            }
        }
    }
}
