package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Map;

public class AreaGsonAdapter implements JsonSerializer<Area>, JsonDeserializer<Area> {

    @Override
    public JsonElement serialize(Area src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject object = new JsonObject();

        object.addProperty("id", src.getId());
        object.addProperty("name", src.getName());
        object.addProperty("priority", src.getPriority());
        object.addProperty("isDefault", src.isDefault());
        object.addProperty("time", src.getTime());
        object.addProperty("overrideTime", src.isOverrideTime());
        object.addProperty("weather", src.getWeather().name());
        object.addProperty("overrideWeather", src.isOverrideWeather());
        object.add("flags", context.serialize(src.getFlags()));

        JsonObject dimension = new JsonObject();
        dimension.addProperty("namespace", src.getDimension().getNamespace());
        dimension.addProperty("path", src.getDimension().getPath());
        object.add("dimension", dimension);

        JsonObject aPosition = new JsonObject();
        aPosition.addProperty("x", src.getaPosition().getX());
        aPosition.addProperty("y", src.getaPosition().getY());
        aPosition.addProperty("z", src.getaPosition().getZ());
        object.add("aPosition", aPosition);

        JsonObject bPosition = new JsonObject();
        bPosition.addProperty("x", src.getbPosition().getX());
        bPosition.addProperty("y", src.getbPosition().getY());
        bPosition.addProperty("z", src.getbPosition().getZ());
        object.add("bPosition", bPosition);

        return object;
    }

    @Override
    public Area deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();

        final String id = object.get("id").getAsString();
        final String name = object.get("name").getAsString();
        final int priority = object.get("priority").getAsInt();
        final boolean isDefault = object.get("isDefault").getAsBoolean();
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

        return new Area(id, name, priority, isDefault, time, overrideTime, weather, overrideWeather, flags, dimension, aPosition, bPosition);
    }
}
