package fr.summumnetwork.skyblockmod.core.network;


import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SCreateRewardsPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CTestPacketData;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum NetworkPacketDataRegistry {

    C2S_CRATE(0, C2SCreateRewardsPacketData.class),
    S2C_TEST(1, S2CTestPacketData.class),
    S2C_AREA(2, S2CAreaPacketData.class),
    ;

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
            if (v.getId() == id) return v.getPacketData();
        }

        return null;
    }
}
