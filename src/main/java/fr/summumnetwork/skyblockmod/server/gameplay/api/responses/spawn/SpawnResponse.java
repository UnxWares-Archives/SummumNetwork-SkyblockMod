package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.spawn;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas.AreaResponse;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;

public class SpawnResponse extends GameApiResponse {

    private Spawn spawn;

    public SpawnResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public SpawnResponse(Spawn spawn) {
        this.spawn = spawn;
    }

    public Spawn getSpawn() {
        return spawn;
    }

    public static class TypeAdapter implements JsonDeserializer<SpawnResponse> {

        @Override
        public SpawnResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new SpawnResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            try{
                final int id = object.get("id").getAsInt();

                final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
                final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

                final JsonObject positionObject = object.get("position").getAsJsonObject();
                final Vector3d position = new Vector3d(positionObject.get("x").getAsDouble(), positionObject.get("y").getAsDouble(), positionObject.get("z").getAsDouble());

                final JsonObject rotationObject = object.get("rotation").getAsJsonObject();
                final Vector2f rotation = new Vector2f(rotationObject.get("yaw").getAsFloat(), rotationObject.get("pitch").getAsFloat());

                return new SpawnResponse(new Spawn(id, dimension, position, rotation));
            } catch (Exception e){
                SkyblockMod.LOGGER.error("[SpawnResponse] Error while deserializing SpawnResponse", e);
                return null;
            }
        }
    }
}
