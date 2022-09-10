package fr.summumnetwork.skyblockmod.core.permissions;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.server.api.ModAPI;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class ModPermissions {

    public static void init() {

    }

    public static Boolean asPlayerPermission(String uuid, String permission) {
        JSONObject permissionsInfo = ModAPI.getPermissionsInfo(uuid);

        try {
            if (!Objects.equals(permissionsInfo.getString("uuid"), uuid)) return false;
            JSONArray permissions = permissionsInfo.getJSONArray("permissions");

            for (Object s : permissions) {
                if (s.toString().equals(permission)) return true;
            }
        } catch (JSONException e) { return false; }
        return false;
    }
}
