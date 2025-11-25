package fr.summumnetwork.skyblockmod.server.api.responses.players;

import com.google.gson.*;
import fr.summumnetwork.basemod.api.manager.ServerManager;
import fr.summumnetwork.basemod.server.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.objects.players.PlayerProfile;

import java.lang.reflect.Type;

public class PlayerProfileResponse extends GameApiResponse {

    private PlayerProfile playerProfile;

    public PlayerProfileResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public PlayerProfileResponse(PlayerProfile playerProfile) {
        this.playerProfile = playerProfile;
    }

    public PlayerProfile getPlayerProfile() {
        return playerProfile;
    }

    public static class TypeAdapter implements JsonDeserializer<PlayerProfileResponse> {

        @Override
        public PlayerProfileResponse deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new PlayerProfileResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            return new PlayerProfileResponse(ServerManager.getProxy().getGson().fromJson(json, PlayerProfile.class));
        }
    }
}
