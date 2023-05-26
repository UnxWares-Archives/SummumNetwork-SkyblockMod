package fr.summumnetwork.skyblockmod.server.database;

import fr.summumnetwork.skyblockmod.server.database.event.EventDatabase;
import fr.summumnetwork.skyblockmod.server.database.ip.IpDatabase;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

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
            register(IpDatabase.class);
            register(PositionsDatabase.class);
            register(EventDatabase.class);
            register(RadioDatabase.class);

            reloadTimer();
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

    private static void reload() {
        databases.forEach((database, connection) -> {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
                connection.close();

                IModDatabase iModDatabase = database.newInstance();

                Connection newConnection = DriverManager.getConnection(iModDatabase.getConnectionUrl());

                if (newConnection == null) return;

                databases.put(database, newConnection);
            } catch (InstantiationException | SQLException | ClassNotFoundException | IllegalAccessException e) {
                e.printStackTrace();
            }
        });

        reloadTimer();
    }

    private static void reloadTimer() {
        final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        final Runnable runnable = new Runnable() {
            int time = 27000;

            @Override
            public void run() {
                if (time > 0) {
                    time--;
                }
                if (time <= 0) {
                    reload();
                    scheduler.shutdown();
                }
            }
        };
        scheduler.scheduleAtFixedRate(runnable, 0, 1, TimeUnit.SECONDS);
    }
}
