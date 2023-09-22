package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class S2CGenericPacket {

    private IPacket packetData;

    public S2CGenericPacket(IPacket packetData) {
        if (packetData.getClass().getSuperclass().equals(S2CPacket.class)) {
            this.packetData = packetData;
        } else {
            SkyblockMod.LOGGER.error("[S2CGenericPacket] : Invalid call of PacketData (id: " + packetData.getId() + ") | PacketData is C2S and not S2C !");
        }
    }

    public static void encode(S2CGenericPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeInt(packet.packetData.getId());

        packet.packetData.write(packetBuffer);
    }

    public static S2CGenericPacket decode(PacketBuffer packetBuffer) {
        int packetDataId = packetBuffer.readInt();
        IPacket packetData = NetworkPacketDataRegistry.getById(packetDataId);

        if (packetData != null) {
            packetData.read(packetBuffer);
            return new S2CGenericPacket(packetData);
        }
        SkyblockMod.LOGGER.info("Error while reading PackData with Id: " + packetDataId);
        return null;
    }

    public static void handle(S2CGenericPacket packet, Supplier<NetworkEvent.Context> context) {
        if (packet.packetData != null) {
            packet.packetData.processClient(context);
        }
    }
}
