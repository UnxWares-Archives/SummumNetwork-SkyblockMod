package fr.summumnetwork.skyblockmod.server.sql;

import fr.summumnetwork.skyblockmod.SkyblockMod;

import java.sql.*;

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
public class ModSQL {
    public static Connection connection = null;
    public static Boolean isConnected;

    public static void init(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();

            connection = DriverManager.getConnection("jdbc:mysql://45.140.165.82/s17479_SummumRadio?user=u17479_xC5aqFpeTR&password=hnJE!8UnDMCnwF!pM!hpFGzc");

            isConnected = true;
        } catch (InstantiationException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }

    public static ResultSet performRequest(String request) {
        if (!isConnected) return null;
        try {
            Statement statement = connection.createStatement();
            if (statement.execute(request)) return statement.getResultSet();
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}
