package fr.summumnetwork.skyblockmod.core.network;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class CPlayPacket<T extends IPacketData> extends IPacket<T> {

    public CPlayPacket(T data) {
        super(data);
    }

    public void sendToServer() {
        NetworkManager.MAIN_CHANNEL.sendToServer(new CPlayGenericPacket(this));
    }
}
