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

import com.google.common.collect.Lists;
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
import java.util.Collections;
import java.util.List;
import java.util.Map;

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

            final List<Area> areas = Lists.newArrayList();

            if (!json.isJsonArray()) return new AreasArrayResponse(Collections.emptyList());

            JsonArray array = json.getAsJsonArray();

            for (int i = 0; i < array.size(); i++) {
                JsonObject object = array.get(i).getAsJsonObject();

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

                areas.add(new Area(id, name, priority, time, overrideTime, weather, overrideWeather, flags, dimension, aPosition, bPosition));
            }

            return new AreasArrayResponse(areas);
        }
    }
}
