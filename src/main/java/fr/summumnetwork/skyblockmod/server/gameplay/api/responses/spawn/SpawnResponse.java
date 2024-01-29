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

            return new SpawnResponse(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(object, Spawn.class));
        }
    }
}
