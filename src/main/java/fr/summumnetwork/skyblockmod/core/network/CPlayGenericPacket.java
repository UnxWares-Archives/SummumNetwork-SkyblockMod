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

public class CPlayGenericPacket {

    private IPacket packetData;

    public CPlayGenericPacket(IPacket packetData) {
        if (packetData.getClass().getSuperclass().equals(CPlayPacket.class)) {
            this.packetData = packetData;
        } else {
            SkyblockMod.LOGGER.error("[CPlayGenericPacket] : Invalid call of PacketData (id: " + packetData.getId() + ") | PacketData is S2C and not C2S !");
        }
    }

    public static void encode(CPlayGenericPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeInt(packet.packetData.getId());

        packet.packetData.write(packetBuffer);
    }

    public static CPlayGenericPacket decode(PacketBuffer packetBuffer) {
        int packetDataId = packetBuffer.readInt();
        IPacket packetData = NetworkPacketRegistry.getById(packetDataId);

        if (packetData != null) {
            packetData.read(packetBuffer);
            return new CPlayGenericPacket(packetData);
        }
        SkyblockMod.LOGGER.info("Error while reading PackData with Id: " + packetDataId);
        return null;
    }

    public static void handle(CPlayGenericPacket packet, Supplier<NetworkEvent.Context> context) {
        if (packet.packetData != null) {
            packet.packetData.processServer(context);
        }
    }
}
