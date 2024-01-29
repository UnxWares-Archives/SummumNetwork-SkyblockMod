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

            return new AFKLocationResponse(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(object, AFKLocation.class));
        }
    }
}
