package fr.summumnetwork.skyblockmod.core.network.impl.server;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.core.network.data.EmptyPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class SAreaMenuPlayPacket extends SPlayPacket<EmptyPacketData> {

    public SAreaMenuPlayPacket() {
        super(new EmptyPacketData());
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        areaManager.showAvailableMenu();
    }

    @Override
    protected int getId() {
        return NetworkPacketRegistry.S_AREA_MENU.getId();
    }
}
