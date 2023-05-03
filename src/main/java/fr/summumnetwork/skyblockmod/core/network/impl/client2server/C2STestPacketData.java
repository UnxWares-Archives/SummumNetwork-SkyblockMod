package fr.summumnetwork.skyblockmod.core.network.impl.client2server;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import fr.summumnetwork.skyblockmod.core.network.C2SPacketData;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class C2STestPacketData extends C2SPacketData {

    private String message;

    public C2STestPacketData() {}

    public C2STestPacketData(String message) {
        this.message = message;
    }

    @Override
    public void read(PacketBuffer input) {
        this.message = input.readUtf();
    }

    @Override
    public void write(PacketBuffer output) {
        output.writeUtf(this.message);
    }

    @Override
    public void process(Supplier<NetworkEvent.Context> context) {
        SkyblockMod.LOGGER.info("[C2STestPacketData] -> " + this.message);
    }

    @Override
    public int getId() {
        return NetworkPacketDataRegistry.C2S_TEST.getId();
    }
}
