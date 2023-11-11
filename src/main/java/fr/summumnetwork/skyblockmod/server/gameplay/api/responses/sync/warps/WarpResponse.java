package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.warps;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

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

            try{
                final int id = object.get("id").getAsInt();

                final String name = object.get("name").getAsString();

                final JsonObject dimensionObject = object.get("dimension").getAsJsonObject();
                final ResourceLocation dimension = new ResourceLocation(dimensionObject.get("namespace").getAsString(), dimensionObject.get("path").getAsString());

                final JsonObject positionObject = object.get("position").getAsJsonObject();
                final Vector3d position = new Vector3d(positionObject.get("x").getAsDouble(), positionObject.get("y").getAsDouble(), positionObject.get("z").getAsDouble());

                final JsonObject rotationObject = object.get("rotation").getAsJsonObject();
                final Vector2f rotation = new Vector2f(rotationObject.get("yaw").getAsFloat(), rotationObject.get("pitch").getAsFloat());

                return new WarpResponse(new Warp(id, name, dimension, position, rotation));
            } catch (Exception e){
                SkyblockMod.LOGGER.error("[WarpResponse] Error while deserializing WarpResponse", e);
                return null;
            }
        }
    }
}
