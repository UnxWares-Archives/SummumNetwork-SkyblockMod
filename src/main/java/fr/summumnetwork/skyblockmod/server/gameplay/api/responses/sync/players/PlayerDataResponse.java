package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.players;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.PlayerData;

import java.lang.reflect.Type;

public class PlayerDataResponse extends GameApiResponse {

    private PlayerData playerData;

    public PlayerDataResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public PlayerDataResponse(PlayerData playerData) {
        this.playerData = playerData;
    }

    public PlayerData getPlayerData() {
        return playerData;
    }

    public static class TypeAdapter implements JsonDeserializer<PlayerDataResponse> {

        @Override
        public PlayerDataResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new PlayerDataResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }
            final Gson gson = SkyblockMod.getServerManager().getGameplayManager().getGson();

            return new PlayerDataResponse(gson.fromJson(object, PlayerData.class));
        }
    }
}
