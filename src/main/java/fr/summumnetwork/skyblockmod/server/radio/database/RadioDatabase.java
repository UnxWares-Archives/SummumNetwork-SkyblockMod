package fr.summumnetwork.skyblockmod.server.radio.database;

import fr.summumnetwork.skyblockmod.server.database.IModDatabase;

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

public class RadioDatabase implements IModDatabase {
    @Override
    public String getConnectionUrl() {
        return "jdbc:mysql://45.140.165.82/s17479_SummumRadio?user=u17479_xC5aqFpeTR&password=hnJE!8UnDMCnwF!pM!hpFGzc";
    }
}
