package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import fr.summumnetwork.skyblockmod.server.objects.Warp;

import java.lang.reflect.Type;

public class WarpGsonAdapter implements JsonSerializer<Warp> {
    @Override
    public JsonElement serialize(Warp src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject object = new JsonObject();

        object.addProperty("id", src.getId());

        object.addProperty("name", src.getName());

        JsonObject dimension = new JsonObject();
        dimension.addProperty("namespace", src.getDimension().getNamespace());
        dimension.addProperty("path", src.getDimension().getPath());
        object.add("dimension", dimension);

        JsonObject position = new JsonObject();
        position.addProperty("x", src.getPosition().x());
        position.addProperty("y", src.getPosition().y());
        position.addProperty("z", src.getPosition().z());
        object.add("position", position);

        JsonObject rotation = new JsonObject();
        rotation.addProperty("yaw", src.getRotation().x);
        rotation.addProperty("pitch", src.getRotation().y);
        object.add("rotation", rotation);

        return object;
    }
}
