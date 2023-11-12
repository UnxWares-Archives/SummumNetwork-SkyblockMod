package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;

public class AFKLocationResponse extends GameApiResponse {

    private AFKLocation afkLocation;

    public AFKLocationResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public AFKLocationResponse(AFKLocation afkLocation) {
        this.afkLocation = afkLocation;
    }

    public AFKLocation getAfkLocation() {
        return afkLocation;
    }

    public static class TypeAdapter implements JsonDeserializer<AFKLocationResponse> {

        @Override
        public AFKLocationResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new AFKLocationResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            try{
                final int id = object.get("id").getAsInt();

                final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
                final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

                final JsonObject positionObject = object.get("position").getAsJsonObject();
                final Vector3d position = new Vector3d(positionObject.get("x").getAsDouble(), positionObject.get("y").getAsDouble(), positionObject.get("z").getAsDouble());

                final JsonObject rotationObject = object.get("rotation").getAsJsonObject();
                final Vector2f rotation = new Vector2f(rotationObject.get("yaw").getAsFloat(), rotationObject.get("pitch").getAsFloat());

                return new AFKLocationResponse(new AFKLocation(id, dimension, position, rotation));
            } catch (Exception e){
                SkyblockMod.LOGGER.error("[AFKLocationResponse] Error while deserializing AFKLocation", e);
                return null;
            }
        }
    }
}
