package fr.summumnetwork.skyblockmod.core.network;


import fr.summumnetwork.skyblockmod.core.network.impl.client2server.C2STestPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.server2client.S2CTestPacketData;

public enum NetworkPacketDataRegistry {

    C2S_TEST(0, C2STestPacketData.class),
    S2C_TEST(1, S2CTestPacketData.class);

    private final int id;
    private final IPacketData packetData;

    NetworkPacketDataRegistry(int id, Class<? extends IPacketData> packetData) {
        this.id = id;

        try {
            this.packetData = packetData.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public int getId() {
        return id;
    }

    public IPacketData getPacketData() {
        return packetData;
    }

    public static IPacketData getById(int id) {
        for (NetworkPacketDataRegistry v : values()) {
            if (v.getId() == id) {
                return v.getPacketData();
            }
        }

        return null;
    }
}
