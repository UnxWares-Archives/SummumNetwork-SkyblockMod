package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.spawn;

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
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

public class SpawnArrayResponse extends GameApiResponse {

    private List<Spawn> spawns;

    public SpawnArrayResponse(String error, int statusCode) { super(error, statusCode); }

    public SpawnArrayResponse(List<Spawn> spawns) {
        this.spawns = spawns;
    }

    public List<Spawn> getSpawns() {
        return spawns;
    }

    public static class TypeAdapter implements JsonDeserializer<SpawnArrayResponse>{

        @Override
        public SpawnArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()){
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")){
                    return new SpawnArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<Spawn> spawns = Lists.newArrayList();

            if (!json.isJsonArray()) return new SpawnArrayResponse(Collections.emptyList());

            JsonArray array = json.getAsJsonArray();

            for (int i = 0; i < array.size(); i++){
                JsonObject object = array.get(i).getAsJsonObject();

                final int id = object.get("id").getAsInt();

                final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
                final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

                final JsonObject positionObject = object.get("position").getAsJsonObject();
                final Vector3d position = new Vector3d(positionObject.get("x").getAsDouble(), positionObject.get("y").getAsDouble(), positionObject.get("z").getAsDouble());

                final JsonObject rotationObject = object.get("rotation").getAsJsonObject();
                final Vector2f rotation = new Vector2f(rotationObject.get("yaw").getAsFloat(), rotationObject.get("pitch").getAsFloat());

                spawns.add(new Spawn(id, dimension, position, rotation));
            }

            return new SpawnArrayResponse(spawns);
        }
    }
}
