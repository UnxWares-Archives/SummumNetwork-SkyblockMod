package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.spawn;

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.Spawn;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class SpawnArrayResponse extends GameApiResponse {

    private List<Spawn> spawns;

    public SpawnArrayResponse(String error, int statusCode) { super(error, statusCode); }

    public SpawnArrayResponse(List<Spawn> spawns) {
        this.spawns = spawns;
    }

    public List<Spawn> getSpawns() {
        return spawns;
    }

    public static class TypeAdapter implements JsonDeserializer<SpawnArrayResponse>{

        @Override
        public SpawnArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()){
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")){
                    return new SpawnArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<Spawn> spawns = Lists.newArrayList();

            if (!json.isJsonArray()) return new SpawnArrayResponse(Collections.emptyList());

            JsonArray array = json.getAsJsonArray();

            for (int i = 0; i < array.size(); i++){
                spawns.add(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(array.get(i), Spawn.class));
            }

            return new SpawnArrayResponse(spawns);
        }
    }
}
