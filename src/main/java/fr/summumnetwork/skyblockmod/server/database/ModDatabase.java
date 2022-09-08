package fr.summumnetwork.skyblockmod.server.database;

import fr.summumnetwork.skyblockmod.server.radio.database.RadioDatabase;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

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
public class ModDatabase {

    private static Map<Class<? extends IModDatabase>, Connection> databases = new HashMap<Class<? extends IModDatabase>, Connection>();

    public static void init(){
        try {

            //Register database classes
            register(RadioDatabase.class);

        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private static void register(Class<? extends IModDatabase> database) throws ClassNotFoundException, InstantiationException, IllegalAccessException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        IModDatabase iModDatabase = database.newInstance();

        Connection connection = DriverManager.getConnection(iModDatabase.getConnectionUrl());

        if (connection == null) return;

        databases.put(database, connection);
    }

    public static boolean databaseExist(Class<? extends IModDatabase> database) {
        return databases.get(database) != null;
    }

    public static ResultSet performRequest(Class<? extends IModDatabase> database, String request) {
        if (!databaseExist(database)) return null;

        try {
            Statement statement = databases.get(database).createStatement();
            if (statement.execute(request)) return statement.getResultSet();
        } catch (SQLException e) { throw new RuntimeException(e); }
        return null;
    }
}
