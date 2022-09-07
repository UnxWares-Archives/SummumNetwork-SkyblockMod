package fr.summumnetwork.skyblockmod.server.setup;

import fr.summumnetwork.skyblockmod.server.radio.sql.SQLConnect;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;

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

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerSetup {

    public static void init(FMLDedicatedServerSetupEvent e){
        SQLConnect.init();
    }
}
