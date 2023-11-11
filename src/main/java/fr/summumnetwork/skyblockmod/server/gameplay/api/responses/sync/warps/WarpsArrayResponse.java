package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.warps;

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class WarpsArrayResponse extends GameApiResponse {

    private List<Warp> warps;

    public WarpsArrayResponse(String error, int statusCode) { super(error, statusCode); }

    public WarpsArrayResponse(List<Warp> warps) {
        this.warps = warps;
    }

    public List<Warp> getWarps() {
        return warps;
    }

    public static class TypeAdapter implements JsonDeserializer<WarpsArrayResponse>{

        @Override
        public WarpsArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()){
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")){
                    return new WarpsArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<Warp> warps = Lists.newArrayList();

            if (!json.isJsonArray()) return new WarpsArrayResponse(Collections.emptyList());

            JsonArray array = json.getAsJsonArray();

            for (int i = 0; i < array.size(); i++){
                JsonObject object = array.get(i).getAsJsonObject();

                final int id = object.get("id").getAsInt();

                final String name = object.get("name").getAsString();

                final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
                final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

                final JsonObject positionObject = object.get("position").getAsJsonObject();
                final Vector3d position = new Vector3d(positionObject.get("x").getAsDouble(), positionObject.get("y").getAsDouble(), positionObject.get("z").getAsDouble());

                final JsonObject rotationObject = object.get("rotation").getAsJsonObject();
                final Vector2f rotation = new Vector2f(rotationObject.get("yaw").getAsFloat(), rotationObject.get("pitch").getAsFloat());

                warps.add(new Warp(id, name, dimension, position, rotation));
            }

            return new WarpsArrayResponse(warps);
        }
    }
}
