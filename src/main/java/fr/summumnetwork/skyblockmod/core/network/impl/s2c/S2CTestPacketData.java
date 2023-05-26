package fr.summumnetwork.skyblockmod.core.network.impl.s2c;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import fr.summumnetwork.skyblockmod.core.network.S2CPacketData;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class S2CTestPacketData extends S2CPacketData {

    private String message;

    public S2CTestPacketData() {}

    public S2CTestPacketData(String message) {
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
        Minecraft.getInstance().player.abilities.flying = false;
        SkyblockMod.LOGGER.info("[S2CTestPacketData] -> " + this.message);
    }

    @Override
    public int getId() {
        return NetworkPacketDataRegistry.S2C_TEST.getId();
    }
}
