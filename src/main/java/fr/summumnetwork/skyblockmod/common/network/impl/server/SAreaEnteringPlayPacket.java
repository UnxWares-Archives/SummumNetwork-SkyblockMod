package fr.summumnetwork.skyblockmod.common.network.impl.server;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.common.network.NetworkManager;
import fr.summumnetwork.basemod.common.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.common.network.data.AreaPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class SAreaEnteringPlayPacket extends SPlayPacket<AreaPacketData> {

    public SAreaEnteringPlayPacket() {
        super(new AreaPacketData());
    }

    public SAreaEnteringPlayPacket(AreaPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        /*final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        areaManager.enterArea(this.getData().getArea());*/
    }

    @Override
    protected int getId() {
        return NetworkManager.getPacketId(SAreaEnteringPlayPacket.class).get();
    }
}
