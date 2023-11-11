package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.players;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.PlayerData;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PlayerDatasArrayResponse extends GameApiResponse {

    private List<PlayerData> playerDatas;

    public PlayerDatasArrayResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public PlayerDatasArrayResponse(List<PlayerData> playerDatas) {
        this.playerDatas = playerDatas;
    }

    public List<PlayerData> getPlayerDatas() {
        return playerDatas;
    }

    public static class TypeAdapter implements JsonDeserializer<PlayerDatasArrayResponse> {

        @Override
        public PlayerDatasArrayResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (json.isJsonNull()) return null;

            if (json.isJsonObject()) {
                final JsonObject object = json.getAsJsonObject();
                if (object.has("error")) {
                    return new PlayerDatasArrayResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
                }
            }

            final List<PlayerData> playerDatas = Lists.newArrayList();
            if (!json.isJsonArray()) return new PlayerDatasArrayResponse(Collections.emptyList());
            final Gson gson = SkyblockMod.getServerManager().getGameplayManager().getGson();

            return new PlayerDatasArrayResponse(Arrays.asList(gson.fromJson(json, PlayerData[].class)));
        }
    }
}

