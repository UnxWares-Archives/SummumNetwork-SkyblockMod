package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.warps;

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.Warp;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector2f;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class WarpsArrayResponse extends GameApiResponse {

    private List<Warp> warps;

    public WarpsArrayResponse(String error, int statusCode) { super(error, statusCode); }

    public WarpsArrayResponse(List<Warp> warps) {
        this.warps = warps;
    }

    public List<Warp> getWarps() {
        return warps;
    }

    public static class TypeAdapter implements JsonDeserializer<WarpsArrayResponse>{

        @Override
        public WarpsArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()){
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")){
                    return new WarpsArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<Warp> warps = Lists.newArrayList();

            if (!json.isJsonArray()) return new WarpsArrayResponse(Collections.emptyList());

            JsonArray array = json.getAsJsonArray();

            for (int i = 0; i < array.size(); i++){
                warps.add(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(array.get(i), Warp.class));
            }

            return new WarpsArrayResponse(warps);
        }
    }
}
