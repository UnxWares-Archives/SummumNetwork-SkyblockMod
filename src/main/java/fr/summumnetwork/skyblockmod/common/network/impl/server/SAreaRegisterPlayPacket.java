package fr.summumnetwork.skyblockmod.common.network.impl.server;

import fr.summumnetwork.basemod.common.network.NetworkManager;
import fr.summumnetwork.basemod.common.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.common.network.data.AreaPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class SAreaRegisterPlayPacket extends SPlayPacket<AreaPacketData> {

    public SAreaRegisterPlayPacket() {
        super(new AreaPacketData());
    }

    public SAreaRegisterPlayPacket(AreaPacketData data) {
        super(data);
    }

    @Override
    public void process(Supplier<NetworkEvent.Context> context) {
        /*final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        areaManager.registerArea(this.getData().getArea());*/
    }

    @Override
    public int getId() {
        return NetworkManager.getPacketId(SAreaRegisterPlayPacket.class).get();
    }
}
