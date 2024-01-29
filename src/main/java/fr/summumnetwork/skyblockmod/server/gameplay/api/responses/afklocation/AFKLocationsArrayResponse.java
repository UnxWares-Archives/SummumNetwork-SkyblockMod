package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.afklocation;

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;
import javafx.scene.control.Skin;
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
                afkLocations.add(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(array.get(i), AFKLocation.class));
            }

            return new AFKLocationsArrayResponse(afkLocations);
        }
    }
}
