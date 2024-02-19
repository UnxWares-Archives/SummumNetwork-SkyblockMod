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

public class SPlayGenericPacket {

    private IPacket packetData;

    public SPlayGenericPacket(IPacket packetData) {
        if (packetData.getClass().getSuperclass().equals(SPlayPacket.class)) {
            this.packetData = packetData;
        } else {
            SkyblockMod.LOGGER.error("[SPlayGenericPacket] : Invalid call of PacketData (id: " + packetData.getId() + ") | PacketData is C2S and not S2C !");
        }
    }

    public static void encode(SPlayGenericPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeInt(packet.packetData.getId());

        packet.packetData.write(packetBuffer);
    }

    public static SPlayGenericPacket decode(PacketBuffer packetBuffer) {
        int packetDataId = packetBuffer.readInt();
        IPacket packetData = NetworkPacketRegistry.getById(packetDataId);

        if (packetData != null) {
            packetData.read(packetBuffer);
            return new SPlayGenericPacket(packetData);
        }
        SkyblockMod.LOGGER.info("Error while reading PackData with Id: " + packetDataId);
        return null;
    }

    public static void handle(SPlayGenericPacket packet, Supplier<NetworkEvent.Context> context) {
        if (packet.packetData != null) {
            packet.packetData.processClient(context);
        }
    }
}
