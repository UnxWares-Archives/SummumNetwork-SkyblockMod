package fr.summumnetwork.skyblockmod.server.database;

import fr.summumnetwork.skyblockmod.server.radio.database.RadioDatabase;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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
public class SQLRequest {
    public static Connection connection;

    public static ArrayList<String> selectFromTable(String objet, String location) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        Statement statement = connection.createStatement();
        ResultSet resultSet;

        resultSet = statement.executeQuery("SELECT `" + objet + "` FROM `" + location + "`");

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static ArrayList<String> selectFromTablePerID(String objet, String location, Integer id) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        Statement statement = connection.createStatement();
        ResultSet resultSet;

        resultSet = statement.executeQuery("SELECT `" + objet + "` FROM `" + location + "` WHERE `id` = " + id);

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static void insert3ObjectInTable(String location, String object1, String object2, String object3, String value1, String value2, String value3) throws SQLException {
        Statement statement = connection.createStatement();

        statement.executeUpdate("INSERT INTO `" + location + "`(`" + object1 + "`, `" + object2 + "`, `" + object3 + "`) VALUES ('" + value1 + "','" + value2 + "','" + value3 + "')");
    }

    public static void insert4ObjectInTable(String location, String object1, String object2, String object3, String object4, String value1, String value2, String value3, String value4) throws SQLException {
        Statement statement = connection.createStatement();

        statement.executeUpdate("INSERT INTO `" + location + "`(`" + object1 + "`, `" + object2 + "`, `" + object3 + "`, `" + object4 + "`) VALUES ('" + value1 + "','" + value2 + "','" + value3 + "','" + value4 + "')");
    }

    public static void deleteLinesInTable(String location) throws SQLException {
        Statement statement = connection.createStatement();

        statement.executeUpdate("DELETE FROM `" + location + "`");
    }

    public static void deleteLineInTablePerId(String location, String object, Integer id) throws SQLException {
        Statement statement = connection.createStatement();

        statement.executeUpdate("DELETE FROM `" + location +"` WHERE `" + object + "` = `" + id + "`");
    }

    public static void setConnection(Connection connection) {
        SQLRequest.connection = connection;
    }
}
