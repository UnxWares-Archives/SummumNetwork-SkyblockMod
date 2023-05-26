package fr.summumnetwork.skyblockmod.core.network;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.PacketDistributor;

public abstract class S2CPacketData implements IPacketData {
    public void sendToClient(ServerPlayerEntity player) {
        NetworkManager.MAIN_CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new S2CGenericPacket(this));
    }
    public void sendToAllClients() {
        NetworkManager.MAIN_CHANNEL.send(PacketDistributor.ALL.noArg(), new S2CGenericPacket(this));
    }
}
