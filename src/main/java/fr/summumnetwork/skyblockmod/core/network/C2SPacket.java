package fr.summumnetwork.skyblockmod.core.network;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class C2SPacket<T extends IPacketData> extends IPacket<T> {

    public C2SPacket(T data) {
        super(data);
    }

    public void sendToServer() {
        NetworkManager.MAIN_CHANNEL.sendToServer(new C2SGenericPacket(this));
    }
}
