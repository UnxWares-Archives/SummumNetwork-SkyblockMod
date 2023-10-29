package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;

import java.lang.reflect.Type;

public class AreaGsonAdapter implements JsonSerializer<Area> {

    @Override
    public JsonElement serialize(Area src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject object = new JsonObject();

        object.addProperty("id", src.getId());
        object.addProperty("name", src.getName());
        object.addProperty("priority", src.getPriority());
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
        aPosition.addProperty("x", src.getaPosition().x());
        aPosition.addProperty("y", src.getaPosition().y());
        aPosition.addProperty("z", src.getaPosition().z());
        object.add("aPosition", aPosition);

        JsonObject bPosition = new JsonObject();
        bPosition.addProperty("x", src.getbPosition().x());
        bPosition.addProperty("y", src.getbPosition().y());
        bPosition.addProperty("z", src.getbPosition().z());
        object.add("bPosition", bPosition);

        return object;
    }
}
