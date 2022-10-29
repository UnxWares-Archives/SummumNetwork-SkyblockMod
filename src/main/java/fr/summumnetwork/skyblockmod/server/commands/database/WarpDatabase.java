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

public class WarpDatabase implements IModDatabase {
    @Override
    public String getConnectionUrl() {
        return "jdbc:mysql://localhost/positions?user=root&password=";
    }

    public static ArrayList<String> selectFromTablePerName(String objet, String location, String name) throws SQLException {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(WarpDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `id` = " + name);

        while (resultSet.next()){
            result.add(resultSet.getString(objet));
        }
        return result;
    }

    public static void insertInTable(String location, String value1, Double value2, Double value3, Double value4){
        ModDatabase.performRequest(WarpDatabase.class,"INSERT INTO `" + location + "`(`name`, `x`, `y`, `z`) VALUES ('" + value1 + "'," + value2 + "," + value3 + ","+ value4 +")");
    }
}
