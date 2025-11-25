package fr.summumnetwork.skyblockmod.common.network.impl.server;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.common.network.NetworkManager;
import fr.summumnetwork.basemod.common.network.SPlayPacket;
import fr.summumnetwork.basemod.common.network.data.EmptyPacketData;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class SAreaMenuPlayPacket extends SPlayPacket<EmptyPacketData> {

    public SAreaMenuPlayPacket() {
        super(new EmptyPacketData());
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        /*final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        areaManager.showAvailableMenu();*/
    }

    @Override
    protected int getId() {
        return NetworkManager.getPacketId(SAreaMenuPlayPacket.class).get();
    }
}
