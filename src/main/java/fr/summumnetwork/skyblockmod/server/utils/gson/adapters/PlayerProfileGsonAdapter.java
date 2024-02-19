package fr.summumnetwork.skyblockmod.server.utils.gson.adapters;

import com.google.gson.*;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.objects.players.PlayerPatreon;
import fr.summumnetwork.skyblockmod.server.objects.players.PlayerProfile;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PlayerProfileGsonAdapter implements JsonSerializer<PlayerProfile>, JsonDeserializer<PlayerProfile> {

    private final SimpleDateFormat dateFormat = SkyblockMod.getServerManager().getGameplayManager().getGameApiManager().getDateFormat();

    @Override
    public JsonElement serialize(PlayerProfile src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject object = new JsonObject();

        object.addProperty("name", src.getName());
        object.addProperty("lastLogin", this.dateFormat.format(src.getLastLogin()));

        return object;
    }

    @Override
    public PlayerProfile deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        final JsonObject object = json.getAsJsonObject();

        try {
            final String id = object.get("id").getAsString();
            final String name = !object.get("name").isJsonNull() ? object.get("name").getAsString() : null;
            final boolean banned = object.get("banned").getAsBoolean();
            final String bannedUtilString = object.get("bannedUntil").getAsString();
            final Date bannedUntil = bannedUtilString.isEmpty() ? null : this.dateFormat.parse(bannedUtilString);
            final int bansAmount = object.get("bansAmount").getAsInt();
            final String lastLoginString = !object.get("lastLogin").isJsonNull() ? object.get("lastLogin").getAsString() : null;
            final Date lastLogin = lastLoginString == null || lastLoginString.isEmpty() ? null : this.dateFormat.parse(lastLoginString);

            final JsonObject patreonObject = object.get("patreon").getAsJsonObject();
            final String patreonUntilString = !patreonObject.get("until").isJsonNull() ? patreonObject.get("until").getAsString() : null;
            final PlayerPatreon patreon = new PlayerPatreon(
                    !patreonObject.get("isPatron").isJsonNull() && patreonObject.get("isPatron").getAsBoolean(),
                !patreonObject.get("type").isJsonNull() ? patreonObject.get("type").getAsString() : null,
                patreonUntilString == null || patreonUntilString.isEmpty() ? null : this.dateFormat.parse(patreonUntilString)
            );

            //TODO: Skyblock Profile
            final String createdAtString = object.get("createdAt").getAsString();
            final Date createdAt = createdAtString == null || createdAtString.isEmpty() ? null : this.dateFormat.parse(createdAtString);

            return new PlayerProfile(id, name, banned, bannedUntil, bansAmount, lastLogin, patreon, createdAt);
        } catch (ParseException e) {
            SkyblockMod.LOGGER.error("[PlayerProfileGsonAdapter] Failed to parse player profile", e);
            return null;
        }
    }
}
