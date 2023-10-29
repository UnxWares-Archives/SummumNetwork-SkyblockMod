package fr.summumnetwork.skyblockmod.core.network.impl.c2s;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.C2SPacket;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.Objects;
import java.util.function.Supplier;

public class C2SAreaDeletePacket extends C2SPacket<AreaPacketData> {

    public C2SAreaDeletePacket() {
        super(new AreaPacketData());

    }
    public C2SAreaDeletePacket(AreaPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        final AreaManager areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();
        System.out.println("New Area deleted by : " + Objects.requireNonNull(context.get().getSender()).getName().getString());
        System.out.println("Data of packet : " + new Gson().toJson(this.getData()));

        areaManager.deleteArea(context.get().getSender(), this.getData().getId());
    }

    @Override
    protected int getId() {
        return NetworkPacketRegistry.C2S_AREA_DELETE.getId();
    }
}
