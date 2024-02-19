package fr.summumnetwork.skyblockmod.core.network;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.fml.network.PacketDistributor;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class SPlayPacket<T extends IPacketData> extends IPacket<T> {

    public SPlayPacket(T data) {
        super(data);
    }

    public void sendToClient(ServerPlayerEntity player) {
        NetworkManager.MAIN_CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new SPlayGenericPacket(this));
    }
    public void sendToAllClients() {
        NetworkManager.MAIN_CHANNEL.send(PacketDistributor.ALL.noArg(), new SPlayGenericPacket(this));
    }
}
