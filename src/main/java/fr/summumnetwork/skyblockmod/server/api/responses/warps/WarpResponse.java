package fr.summumnetwork.skyblockmod.server.api.responses.warps;

import com.google.gson.*;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.objects.Warp;

import java.lang.reflect.Type;

public class WarpResponse extends GameApiResponse {

    private Warp warp;

    public WarpResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public WarpResponse(Warp warp) {
        this.warp = warp;
    }

    public Warp getWarp() {
        return warp;
    }

    public static class TypeAdapter implements JsonDeserializer<WarpResponse> {

        @Override
        public WarpResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new WarpResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            return new WarpResponse(ServerManager.getProxy().getGson().fromJson(object, Warp.class));
        }
    }
}
