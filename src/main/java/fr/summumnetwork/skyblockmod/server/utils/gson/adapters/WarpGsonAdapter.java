package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;

public class WarpGsonAdapter implements JsonSerializer<Warp>, JsonDeserializer<Warp> {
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
        position.addProperty("x", src.getPosition().getX());
        position.addProperty("y", src.getPosition().getY());
        position.addProperty("z", src.getPosition().getZ());
        object.add("position", position);

        JsonObject rotation = new JsonObject();
        rotation.addProperty("yaw", src.getRotation().x);
        rotation.addProperty("pitch", src.getRotation().y);
        object.add("rotation", rotation);

        return object;
    }

    @Override
    public Warp deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();

        final String id = object.get("id").getAsString();

        final String name = object.get("name").getAsString();

        final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
        final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

        final JsonObject positionObject = object.get("position").getAsJsonObject();
        final Vector3d position = new Vector3d(positionObject.get("x").getAsDouble(), positionObject.get("y").getAsDouble(), positionObject.get("z").getAsDouble());

        final JsonObject rotationObject = object.get("rotation").getAsJsonObject();
        final Vector2f rotation = new Vector2f(rotationObject.get("yaw").getAsFloat(), rotationObject.get("pitch").getAsFloat());

        return new Warp(id, name, dimension, position, rotation);
    }
}
