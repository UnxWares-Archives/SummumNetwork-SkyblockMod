package fr.summumnetwork.skyblockmod.server.radio.sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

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

public class SQLConnect {
    public Connection databaseConnect;
    public String urlBase,host,database,user,password;

    public SQLConnect(String urlBase, String host, String database, String user, String password) {
        this.urlBase = urlBase;
        this.host = host;
        this.database = database;
        this.user = user;
        this.password = password;
    }

    public void connection(){
        if (!isConnected()) {
            try {
                databaseConnect = DriverManager.getConnection(urlBase + host + "/" + database, user, password);
                System.out.println("SummumNetwork -> La base de donnée est correctement connectée");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    public boolean isConnected() {
        return databaseConnect != null;
    }

    public Connection getDatabaseConnect() {
        return databaseConnect;
    }
}
