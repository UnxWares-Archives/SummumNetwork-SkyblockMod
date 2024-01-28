package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.areas;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.vector.Vector3d;

import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class AreasArrayResponse extends GameApiResponse {

    private List<Area> areas;

    public AreasArrayResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public AreasArrayResponse(List<Area> areas) {
        this.areas = areas;
    }

    public List<Area> getAreas() {
        return areas;
    }

    public static class TypeAdapter implements JsonDeserializer<AreasArrayResponse> {

        @Override
        public AreasArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {

            if (json.isJsonNull()) return null;

            if (json.isJsonObject()) {
                final JsonObject object = json.getAsJsonObject();

                if (object.has("error")) {
                    return new AreasArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<Area> areas = Lists.newArrayList();

            if (!json.isJsonArray()) return new AreasArrayResponse(Collections.emptyList());

            JsonArray array = json.getAsJsonArray();

            for (int i = 0; i < array.size(); i++) {
                areas.add(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(array.get(i), Area.class));
            }

            return new AreasArrayResponse(areas);
        }
    }
}
