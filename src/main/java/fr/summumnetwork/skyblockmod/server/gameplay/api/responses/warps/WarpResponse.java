package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.warps;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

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

            return new WarpResponse(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(object, Warp.class));
        }
    }
}
