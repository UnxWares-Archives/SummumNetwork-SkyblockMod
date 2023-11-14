package fr.summumnetwork.skyblockmod.core.network.impl.s2c;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.S2CPacket;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class S2CAreaEnteringPacket extends S2CPacket<AreaPacketData> {

    public S2CAreaEnteringPacket() {
        super(new AreaPacketData());
    }

    public S2CAreaEnteringPacket(AreaPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        areaManager.enterArea(this.getData().getArea());
    }

    @Override
    protected int getId() {
        return NetworkPacketRegistry.S2C_AREA_ENTERING.getId();
    }
}
