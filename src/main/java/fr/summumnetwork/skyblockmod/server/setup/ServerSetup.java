package fr.summumnetwork.skyblockmod.server.setup;

import fr.summumnetwork.skyblockmod.common.commands.RadioCommand;
import fr.summumnetwork.skyblockmod.server.radio.sql.SQLConnect;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLDedicatedServerSetupEvent;

@OnlyIn(Dist.DEDICATED_SERVER)
public class ServerSetup {

    public static SQLConnect sqlConnect;
    public static RadioCommand radioManage;

    public static void init(FMLDedicatedServerSetupEvent e){
        sqlConnect = new SQLConnect("jdbc:mysql://","45.140.165.82","s17479_SummumRadio","u17479_xC5aqFpeTR","hnJE!8UnDMCnwF!pM!hpFGzc");
        sqlConnect.connection();
    }
}
