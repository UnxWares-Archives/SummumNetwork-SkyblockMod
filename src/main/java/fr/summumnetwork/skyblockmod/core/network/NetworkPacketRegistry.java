package fr.summumnetwork.skyblockmod.core.network;


import fr.summumnetwork.skyblockmod.core.network.impl.client.CAreaDeletePlayPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.client.CAreaUpdatePlayPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.server.*;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SAreaDeletePacket;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SAreaUpdatePacket;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SCreateRewardsPacket;
import fr.summumnetwork.skyblockmod.core.network.impl.s2c.*;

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


    S_AREA_REGISTER(0, SAreaRegisterPlayPacket.class),
    S_AREA_DELETE(1, SAreaDeletePlayPacket.class),
    S_AREA_MENU(2, SAreaMenuPlayPacket.class),
    S_AREA_ENTERING(3, SAreaEnteringPlayPacket.class),
    C_AREA_UPDATE(4, CAreaUpdatePlayPacket.class),
    C_AREA_DELETE(5, CAreaDeletePlayPacket.class),
    S2C_ABILITIES(6, S2CAbilitiesPacket.class)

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
