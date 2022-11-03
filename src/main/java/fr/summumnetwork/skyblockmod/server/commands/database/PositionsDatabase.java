package fr.summumnetwork.skyblockmod.server.commands.database;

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

    public static ArrayList<String> selectFromTable(String objet, String location) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class, "SELECT `" + objet + "` FROM `" + location + "`");

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static Double selectFromWarpTablePerName(String objet, String location, String name) throws SQLException {
        Double result = null;
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(PositionsDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `name` = '" + name + "'");

        while (resultSet.next()){
            result=resultSet.getDouble(objet);
        }
        return result;
    }

    public static void insertInWarpTable(String location, String value1, Double value2, Double value3, Double value4){
        System.out.println("INSERT INTO `" + location + "`(`name`,`x`,`y`,`z`) VALUES ('" + value1 + "'," + value2 + "," + value3 + ","+ value4 +")");
        ModDatabase.performRequest(PositionsDatabase.class,"INSERT INTO `" + location + "`(`name`,`x`,`y`,`z`) VALUES ('" + value1 + "'," + value2 + "," + value3 + ","+ value4 +")");
    }

    public static void deleteLinesInWarpTable(String location, String name){
        ModDatabase.performRequest(PositionsDatabase.class,"DELETE FROM `" + location + "`WHERE `name` = '" + name + "'");
    }
}
