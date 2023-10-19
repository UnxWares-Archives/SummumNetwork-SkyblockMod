package fr.summumnetwork.skyblockmod.core.network.impl.c2s;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.gson.Gson;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.C2SPacket;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.Objects;
import java.util.function.Supplier;

public class C2SAreaUpdatePacket extends C2SPacket<AreaPacketData> {

    public C2SAreaUpdatePacket() {
        super(new AreaPacketData());
    }

    public C2SAreaUpdatePacket(AreaPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        final AreaManager areaManager = SkyblockMod.getServerManager().getGameplayManager().getAreaManager();
        System.out.println("New Area updated by : " + Objects.requireNonNull(context.get().getSender()).getName().getString());
        System.out.println("Data of packet : " + new Gson().toJson(this.getData()));

        final Area area = new Area(this.getData().getId(), this.getData().getName(), this.getData().getPriority(),
                this.getData().getTime(), this.getData().isOverrideTime(), this.getData().getWeather(), this.getData().isOverrideWeather(),
                null, this.getData().getDimension(), this.getData().getaPosition(), this.getData().getbPosition());

        areaManager.registerArea(area);
    }

    @Override
    protected int getId() {
        return NetworkPacketRegistry.C2S_AREA_UPDATE.getId();
    }
}
