package fr.summumnetwork.skyblockmod.core.network.client.radio;

import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import fr.summumnetwork.skyblockmod.server.radio.sql.SQLRequest;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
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
public class RadioListRequestPacket {



    public RadioListRequestPacket() {

    }

    public static void encode(RadioListRequestPacket packet, PacketBuffer packetBuffer) {

    }

    public static RadioListRequestPacket decode(PacketBuffer packetBuffer) {
        return new RadioListRequestPacket();
    }

    public static void handle(RadioListRequestPacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            ServerPlayerEntity player = context.get().getSender();

            try {
                Integer tableSize = SQLRequest.selectFromTable("id", "list").size();
                Integer startValue = Integer.parseInt(SQLRequest.selectFromTable("id", "list").get(0));
                int count = 0;
                while (count != tableSize) {
                    count = count + 1;
                    MessageUtil.send(player, String.valueOf(SQLRequest.selectFromTablePerID("id", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("title", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("author", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("path", "list", startValue + count - 1).get(0)) + ", " + String.valueOf(SQLRequest.selectFromTablePerID("added date", "list", startValue + count - 1).get(0)));
                }
            } catch (Exception e) {
                MessageUtil.send(player, "§6§lSummum§r§lNetwork §r§7-> §rIl n'y a aucune musique de disponible !");
            }
        });
        context.get().setPacketHandled(true);
    }
}
