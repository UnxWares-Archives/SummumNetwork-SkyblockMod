package fr.summumnetwork.skyblockmod.server.radio.database;

import fr.summumnetwork.skyblockmod.server.database.IModDatabase;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class RadioDatabase implements IModDatabase {
    @Override
    public String getConnectionUrl() {
        return "jdbc:mysql://192.168.0.14/snc_radio?user=snc_radio&password=K8huL8N8rrnuaWqK73p99mNHW6zSSnAdjq58nQ288925mT947FnW5AyRmB99JGiG4JpA2wQQXZ2wz92mpK3m23DXmkj3iX7MUf389Q9MQ2TyEy9cLRv2S2g4b6ekm9yY";
    }

    public static ArrayList<String> selectFromTable(String objet, String location) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(RadioDatabase.class, "SELECT `" + objet + "` FROM `" + location + "`");

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static ArrayList<String> selectFromTablePerID(String objet, String location, Integer id) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(RadioDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `id` = " + id);

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static void insert3ObjectInTable(String location, String object1, String object2, String object3, String value1, String value2, String value3){
        ModDatabase.performRequest(RadioDatabase.class,"INSERT INTO `" + location + "`(`" + object1 + "`, `" + object2 + "`, `" + object3 + "`) VALUES ('" + value1 + "','" + value2 + "','" + value3 + "')");
    }

    public static void insert4ObjectInTable(String location, String object1, String object2, String object3, String object4, String value1, String value2, String value3, String value4){
        ModDatabase.performRequest(RadioDatabase.class,"INSERT INTO `" + location + "`(`" + object1 + "`, `" + object2 + "`, `" + object3 + "`, `" + object4 + "`) VALUES ('" + value1 + "','" + value2 + "','" + value3 + "','" + value4 + "')");
    }

    public static void deleteLinesInTable(String location){
        ModDatabase.performRequest(RadioDatabase.class,"DELETE FROM `" + location + "`");
    }

    public static void deleteLineInTablePerId(String location, String object, Integer id){
        ModDatabase.performRequest(RadioDatabase.class,"DELETE FROM `" + location +"` WHERE `" + object + "` = `" + id + "`");
    }
}
