package fr.summumnetwork.skyblockmod.server.api;

import com.google.gson.JsonObject;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ModAPI {

    private static final String API_URL = "https://api.summum-network.net/v1/";

    public static void init() {

    }

    public static JSONObject getPermissionsInfo(String uuid) {
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL( "https://api.summum-network.net/v1/game/skyblock/permissions").openConnection();
            connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
            connection.setRequestProperty("http.agent", "Chrome");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");
            connection.setDoOutput(true);
            connection.setRequestMethod("POST");

            OutputStream os = connection.getOutputStream();
            os.write(("{ \"uuid\": \"" + uuid + "\", \"token\": \"UaS|#gvPmM|pLhe^6$753Y<KWhi{(3nRK9y2(6=(}MTs93v?@559aiDbF3T9S%#2\" }").getBytes());

            connection.connect();

            int responseCode = connection.getResponseCode();

            if (responseCode != 200) {
                SkyblockMod.LOGGER.error("HttpRequestCode: " + responseCode);
            } else {

                StringBuilder result = new StringBuilder();
                String line;
                BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()));

                while ((line = br.readLine()) != null) {
                    result.append(line);
                }

                return new JSONObject(result.toString());
            }

        } catch (IOException e) {
            return new JSONObject("{\"error\": \"Server unreachable\"}");
        }
        return new JSONObject();
    }
}
