package fr.summumnetwork.skyblockmod.core.network;


import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SCreateRewardsPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CTestPacket;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum NetworkPacketDataRegistry {

    C2S_CRATE(0, C2SCreateRewardsPacket.class),
    S2C_TEST(1, S2CTestPacket.class),
    S2C_AREA(2, S2CAreaPacket.class),
    ;

    private final int id;
    private final IPacket packetData;

    NetworkPacketDataRegistry(int id, Class<? extends IPacket> packetData) {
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

    public IPacket getPacketData() {
        return packetData;
    }

    public static IPacket getById(int id) {
        for (NetworkPacketDataRegistry v : values()) {
            if (v.getId() == id) return v.getPacketData();
        }

        return null;
    }
}
