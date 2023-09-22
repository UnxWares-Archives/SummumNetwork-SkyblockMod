package fr.summumnetwork.skyblockmod.core.network.impl.s2c;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import fr.summumnetwork.skyblockmod.core.network.S2CPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;

import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class S2CTestPacket extends S2CPacket {

    private String message;

    public S2CTestPacket() {
        super(null);
    }

    public S2CTestPacket(String message) {
        super(null);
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
    public void process(Supplier context) {
        Minecraft.getInstance().player.abilities.flying = false;
        SkyblockMod.LOGGER.info("[S2CTestPacketData] -> " + this.message);
    }

    @Override
    public int getId() {
        return NetworkPacketDataRegistry.S2C_TEST.getId();
    }
}
