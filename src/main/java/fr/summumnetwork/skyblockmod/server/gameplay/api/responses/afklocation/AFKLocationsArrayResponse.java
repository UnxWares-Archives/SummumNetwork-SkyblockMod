package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation;

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class AFKLocationsArrayResponse extends GameApiResponse {

    private List<AFKLocation> afkLocations;

    public AFKLocationsArrayResponse(String error, int statusCode) { super(error, statusCode); }

    public AFKLocationsArrayResponse(List<AFKLocation> afkLocations) {
        this.afkLocations = afkLocations;
    }

    public List<AFKLocation> getAfkLocations() {
        return afkLocations;
    }

    public static class TypeAdapter implements JsonDeserializer<AFKLocationsArrayResponse>{

        @Override
        public AFKLocationsArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()){
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")){
                    return new AFKLocationsArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<AFKLocation> afkLocations = Lists.newArrayList();

            if (!json.isJsonArray()) return new AFKLocationsArrayResponse(Collections.emptyList());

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

                afkLocations.add(new AFKLocation(id, dimension, position, rotation));
            }

            return new AFKLocationsArrayResponse(afkLocations);
        }
    }
}
