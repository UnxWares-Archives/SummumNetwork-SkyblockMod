package fr.summumnetwork.skyblockmod.server.database.positions;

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

public class PositionsDatabase implements IModDatabase {
    @Override
    public String getConnectionUrl() {
        return "jdbc:mysql://127.0.0.1/positions?user=root&password=";
    }

    public static ArrayList<String> selectFromTable(String objet, String location){
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class, "SELECT `" + objet + "` FROM `" + location + "`");

        if (resultSet == null) return result;

        try{while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }}catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static ArrayList<String> selectFromTableAndList(ArrayList<String> arrayList, String additionalString){
        arrayList.add(additionalString);
        return arrayList;
    }

    public static Double selectFromWarpTablePerName(String objet, String location, String name) {
        Double result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "'");

        try {
            while (resultSet.next()){
                result=resultSet.getDouble(objet);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static Float selectFromWarpTablePerNameOrient(String objet, String location, String name) {
        Float result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "'");

        try {
            while (resultSet.next()){
                result=resultSet.getFloat(objet);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static String selectFromWarpTablePerNameWorld(String objet, String location, String name) {
        String result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "'");

        try {
            while (resultSet.next()){
                result=resultSet.getString(objet);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static Double selectFromSpawnTable(String objet, String location) {
        Double result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "`");

        try {
            while (resultSet.next()){
                result=resultSet.getDouble(objet);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static Float selectFromSpawnTableOrient(String objet, String location) {
        Float result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "`");

        try {
            while (resultSet.next()){
                result=resultSet.getFloat(objet);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static String selectFromSpawnTableWorld(String objet, String location) {
        String result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "`");

        try {
            while (resultSet.next()){
                result=resultSet.getString(objet);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static ArrayList<String> selectFromHomeTablePerPseudo(String objet, String location, String pseudo) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `pseudo` = '" + pseudo + "'");

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static Double selectFromHomeTablePerNameAndPseudo(String objet, String location, String name, String pseudo) throws SQLException {
        Double result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "' AND `pseudo` = '" + pseudo + "'");

        while (resultSet.next()){
            result=resultSet.getDouble(objet);
        }
        return result;
    }

    public static void insertInWarpTable(String location, String value1, Double value2, Double value3, Double value4, Float value5, Float value6, String value7){
        ModDatabase.performRequest(PositionsDatabase.class,"INSERT INTO `" + location + "`(`name`,`x`,`y`,`z`,`yaw`,`pitch`,`world`) VALUES ('" + value1 + "'," + value2 + "," + value3 + ","+ value4 +"," + value5 +"," + value6 +",'" + value7 +"')");
    }

    public static void insertInHomeTable(String location, String value1, String value2, Double value3, Double value4, Double value5){
        ModDatabase.performRequest(PositionsDatabase.class,"INSERT INTO `" + location + "`(`pseudo`,`name`,`x`,`y`,`z`) VALUES ('" + value1 + "','" + value2 + "'," + value3 + ","+ value4 +"," + value5 +")");
    }

    public static void insertInSpawnTable(String location, Double value1, Double value2, Double value3, Float value4, Float value5, String value6){
        ModDatabase.performRequest(PositionsDatabase.class,"INSERT INTO `" + location + "`(`x`,`y`,`z`,`yaw`,`pitch`,`world`) VALUES (" + value1 + "," + value2 + ","+ value3 +"," + value4 +"," + value5 +",'" + value6 +"')");
    }

    public static void deleteLinesInWarpTable(String location, String name){
        ModDatabase.performRequest(PositionsDatabase.class,"DELETE FROM `" + location + "`WHERE `name` = '" + name + "'");
    }

    public static void deleteLinesInSpawnTable(String location){
        ModDatabase.performRequest(PositionsDatabase.class,"DELETE FROM `" + location + "`");
    }

    public static void deleteLinesInHomeTable(String location, String pseudo, String name){
        ModDatabase.performRequest(PositionsDatabase.class,"DELETE FROM `" + location + "`WHERE `name` = '" + name + "' AND `pseudo` = '" + pseudo + "'");
    }
}
