package fr.summumnetwork.skyblockmod.core.network;

public abstract class C2SPacketData implements IPacketData {
    public void sendToServer() {
        NetworkManager.MAIN_CHANNEL.sendToServer(new C2SGenericPacket(this));
    }
}
