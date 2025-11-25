package fr.summumnetwork.skyblockmod.server.api.responses.afklocation;

import com.google.gson.*;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.objects.AFKLocation;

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

            return new AFKLocationResponse(ServerManager.getProxy().getGson().fromJson(object, AFKLocation.class));
        }
    }
}
