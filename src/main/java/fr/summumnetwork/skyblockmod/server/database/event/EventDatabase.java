package fr.summumnetwork.skyblockmod.server.database.event;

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

public class EventDatabase implements IModDatabase {
    @Override
    public String getConnectionUrl() {
        return "jdbc:mysql://127.0.0.1/positions?user=root&password=";
    }

    public static ArrayList<String> selectFromTable(String objet, String location) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(EventDatabase.class, "SELECT `" + objet + "` FROM `" + location + "`");

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static Double selectFromWarpTablePerName(String objet, String location, String name) throws SQLException {
        Double result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(EventDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "'");

        while (resultSet.next()){
            result=resultSet.getDouble(objet);
        }
        return result;
    }

    public static ArrayList<String> selectFromHomeTablePerPseudo(String objet, String location, String pseudo) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(EventDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `pseudo` = '" + pseudo + "'");

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static Double selectFromHomeTablePerNameAndPseudo(String objet, String location, String name, String pseudo) throws SQLException {
        Double result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(EventDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "' AND `pseudo` = '" + pseudo + "'");

        while (resultSet.next()){
            result=resultSet.getDouble(objet);
        }
        return result;
    }

    public static void insertInWarpTable(String location, String value1, Double value2, Double value3, Double value4){
        ModDatabase.performRequest(EventDatabase.class,"INSERT INTO `" + location + "`(`name`,`x`,`y`,`z`) VALUES ('" + value1 + "'," + value2 + "," + value3 + ","+ value4 +")");
    }

    public static void insertInHomeTable(String location, String value1, String value2, Double value3, Double value4, Double value5){
        ModDatabase.performRequest(EventDatabase.class,"INSERT INTO `" + location + "`(`pseudo`,`name`,`x`,`y`,`z`) VALUES ('" + value1 + "','" + value2 + "'," + value3 + ","+ value4 +"," + value5 +")");
    }

    public static void deleteLinesInWarpTable(String location, String name){
        ModDatabase.performRequest(EventDatabase.class,"DELETE FROM `" + location + "`WHERE `name` = '" + name + "'");
    }

    public static void deleteLinesInHomeTable(String location, String pseudo, String name){
        ModDatabase.performRequest(EventDatabase.class,"DELETE FROM `" + location + "`WHERE `name` = '" + name + "' AND `pseudo` = '" + pseudo + "'");
    }
}
