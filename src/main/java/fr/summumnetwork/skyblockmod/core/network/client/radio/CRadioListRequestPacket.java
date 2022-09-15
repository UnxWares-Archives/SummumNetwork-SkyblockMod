package fr.summumnetwork.skyblockmod.core.network.client.radio;

import fr.summumnetwork.skyblockmod.core.utils.MessageUtils;
import fr.summumnetwork.skyblockmod.server.radio.database.RadioDatabase;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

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
public class CRadioListRequestPacket {



    public CRadioListRequestPacket() {

    }

    public static void encode(CRadioListRequestPacket packet, PacketBuffer packetBuffer) {

    }

    public static CRadioListRequestPacket decode(PacketBuffer packetBuffer) {
        return new CRadioListRequestPacket();
    }

    public static void handle(CRadioListRequestPacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            ServerPlayerEntity player = context.get().getSender();

            try {
                Integer tableSize = RadioDatabase.selectFromTable("id", "list").size();
                Integer startValue = Integer.parseInt(RadioDatabase.selectFromTable("id", "list").get(0));
                int count = 0;
                while (count != tableSize) {
                    count = count + 1;
                    MessageUtils.send(player, String.valueOf(RadioDatabase.selectFromTablePerID("id", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("title", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("author", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("path", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(RadioDatabase.selectFromTablePerID("added date", "list", startValue + count - 1).get(0)));
                }
            } catch (Exception e) {
                MessageUtils.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucune musique de disponible !");
            }
        });
        context.get().setPacketHandled(true);
    }
}
