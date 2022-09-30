package fr.summumnetwork.skyblockmod.core.network.client;

import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class CGetCrateRewardsPacket {

    String username;

    public CGetCrateRewardsPacket(String username) {
        this.username = username;
    }

    public static void encode(CGetCrateRewardsPacket packet, PacketBuffer packetBuffer) {
        packetBuffer.writeUtf(packet.username);
    }

    public static CGetCrateRewardsPacket decode(PacketBuffer packetBuffer) {
        String username = packetBuffer.readUtf();
        return new CGetCrateRewardsPacket(username);
    }

    public static void handle(CGetCrateRewardsPacket packet, Supplier<NetworkEvent.Context> context) {
        context.get().enqueueWork(() -> {
            String username = packet.username;

            CrateTile.getRewards(username);
        });
        context.get().setPacketHandled(true);
    }
}
