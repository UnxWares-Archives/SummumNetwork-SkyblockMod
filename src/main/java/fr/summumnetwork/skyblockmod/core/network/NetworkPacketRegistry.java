package fr.summumnetwork.skyblockmod.core.network;


import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SAreaDeletePacket;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SAreaUpdatePacket;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SCreateRewardsPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaDeletePacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaEnteringPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaMenuPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.S2CAreaRegisterPacket;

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

public enum NetworkPacketRegistry {

    C2S_CRATE(0, C2SCreateRewardsPacket.class),
    S2C_AREA_REGISTER(1, S2CAreaRegisterPacket.class),
    S2C_AREA_DELETE(2, S2CAreaDeletePacket.class),
    S2C_AREA_MENU(3, S2CAreaMenuPacket.class),
    S2C_AREA_ENTERING(4, S2CAreaEnteringPacket.class),
    C2S_AREA_UPDATE(5, C2SAreaUpdatePacket.class),
    C2S_AREA_DELETE(6, C2SAreaDeletePacket.class),
    ;

    private final int id;
    private final IPacket packetData;

    NetworkPacketRegistry(int id, Class<? extends IPacket> packetData) {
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
        for (NetworkPacketRegistry v : values()) {
            if (v.getId() == id) return v.getPacketData();
        }

        return null;
    }
}
