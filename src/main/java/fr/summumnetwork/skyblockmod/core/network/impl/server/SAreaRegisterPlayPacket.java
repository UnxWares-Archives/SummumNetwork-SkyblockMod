package fr.summumnetwork.skyblockmod.core.network.impl.server;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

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

public class SAreaRegisterPlayPacket extends SPlayPacket<AreaPacketData> {

    public SAreaRegisterPlayPacket() {
        super(new AreaPacketData());
    }

    public SAreaRegisterPlayPacket(AreaPacketData data) {
        super(data);
    }

    @Override
    public void process(Supplier<NetworkEvent.Context> context) {
        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        areaManager.registerArea(this.getData().getArea());
    }

    @Override
    public int getId() {
        return NetworkPacketRegistry.S_AREA_REGISTER.getId();
    }
}
