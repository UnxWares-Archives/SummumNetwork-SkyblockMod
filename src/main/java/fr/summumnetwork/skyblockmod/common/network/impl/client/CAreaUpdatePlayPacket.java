package fr.summumnetwork.skyblockmod.common.network.impl.client;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.Gson;
import fr.summumnetwork.basemod.common.network.CPlayPacket;
import fr.summumnetwork.basemod.common.network.NetworkManager;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.Objects;
import java.util.function.Supplier;

public class CAreaUpdatePlayPacket extends CPlayPacket<AreaPacketData> {

    public CAreaUpdatePlayPacket() {
        super(new AreaPacketData());
    }

    public CAreaUpdatePlayPacket(AreaPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        /*final AreaManager areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();
        System.out.println("New Area updated by : " + Objects.requireNonNull(context.get().getSender()).getName().getString());
        System.out.println("Data of packet : " + new Gson().toJson(this.getData()));

        areaManager.registerArea(context.get().getSender(), this.getData().getArea());*/
    }

    @Override
    protected int getId() {
        return NetworkManager.getPacketId(CAreaUpdatePlayPacket.class).get();
    }
}
