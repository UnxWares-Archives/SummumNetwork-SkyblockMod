package fr.summumnetwork.skyblockmod.server.database.ip;

import fr.summumnetwork.skyblockmod.server.database.IModDatabase;
import fr.summumnetwork.skyblockmod.server.database.ModDatabase;
import fr.summumnetwork.skyblockmod.server.database.positions.PositionsDatabase;
import fr.summumnetwork.skyblockmod.server.database.radio.RadioDatabase;
import org.lwjgl.system.CallbackI;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class IpDatabase implements IModDatabase {

    @Override
    public String getConnectionUrl() {
        return "jdbc:mysql://localhost/ipdb?user=root&password=";
    }

    public static ArrayList<String> selectFromTable(String objet, String location) {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(IpDatabase.class, "SELECT `" + objet + "` FROM `" + location + "`");

        try{
            while (resultSet.next()){
                result.add(resultSet.getString(objet));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static ArrayList<String> selectFromTablePerPlayer(String objet, String location, String player) {
        ArrayList<String> result = new ArrayList<>();
        ResultSet resultSet;

        resultSet = ModDatabase.performRequest(IpDatabase.class,"SELECT `" + objet + "` FROM `" + location + "` WHERE `pseudo` = '" + player + "'");
        try {
            while (resultSet.next()) {
                result.add(resultSet.getString(objet));
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return result;
    }

    public static void insert2ObjectInTable(String location, String object1, String object2, String value1, String value2){
        ModDatabase.performRequest(IpDatabase.class,"INSERT INTO `" + location + "`(`" + object1 + "`, `" + object2 + "`) VALUES ('" + value1 + "','" + value2 + "')");
    }
}
