package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class C2SGenericPacket {

    private IPacketData packetData;

    public C2SGenericPacket(IPacketData packetData) {
        if (packetData.getClass().getSuperclass().equals(C2SPacketData.class)) {
            this.packetData = packetData;
        } else {
            SkyblockMod.LOGGER.error("[C2SGenericPacket] : Invalid call of PacketData (id: " + packetData.getId() + ") | PacketData is S2C and not C2S !");
        }
    }

    public static void encode(C2SGenericPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeInt(packet.packetData.getId());

        packet.packetData.write(packetBuffer);
    }

    public static C2SGenericPacket decode(PacketBuffer packetBuffer) {
        int packetDataId = packetBuffer.readInt();
        IPacketData packetData = NetworkPacketDataRegistry.getById(packetDataId);

        if (packetData != null) {
            packetData.read(packetBuffer);
            return new C2SGenericPacket(packetData);
        }
        SkyblockMod.LOGGER.info("Error while reading PackData with Id: " + packetDataId);
        return null;
    }

    public static void handle(C2SGenericPacket packet, Supplier<NetworkEvent.Context> context) {
        if (packet.packetData != null) {
            packet.packetData.processServer(context);
        }
    }
}
