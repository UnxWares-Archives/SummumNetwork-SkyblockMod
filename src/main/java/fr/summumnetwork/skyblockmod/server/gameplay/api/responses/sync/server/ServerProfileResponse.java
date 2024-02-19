package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.server;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;
import fr.summumnetwork.skyblockmod.server.objects.ServerProfile;

import java.lang.reflect.Type;

public class ServerProfileResponse extends GameApiResponse {
    private ServerProfile serverProfile;

    public ServerProfileResponse(ServerProfile serverProfile) {
        this.serverProfile = serverProfile;
    }

    public ServerProfileResponse(String error, int statusCode) {
        super(error, statusCode);
    }

    public ServerProfile getServerProfile() {
        return serverProfile;
    }

    public static class TypeAdapter implements JsonDeserializer<ServerProfileResponse> {

        @Override
        public ServerProfileResponse deserialize(JsonElement json, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {

            if (json.isJsonNull() || !json.isJsonObject()) return null;

            final JsonObject object = json.getAsJsonObject();

            if (object.has("error")) {
                return new ServerProfileResponse(object.get("error").getAsString(), object.get("statusCode").getAsInt());
            }

            return new ServerProfileResponse(SkyblockMod.getServerManager().getGameplayManager().getGson().fromJson(json, ServerProfile.class));
        }
    }
}
