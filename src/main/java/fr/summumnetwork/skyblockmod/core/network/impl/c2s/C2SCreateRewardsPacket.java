package fr.summumnetwork.skyblockmod.core.network.impl.c2s;

import fr.summumnetwork.skyblockmod.core.network.C2SPacket;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import net.minecraft.network.PacketBuffer;

import java.util.function.Supplier;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class C2SCreateRewardsPacket extends C2SPacket {

    private String playerName;

    public C2SCreateRewardsPacket() {
        super(null);
    }

    public C2SCreateRewardsPacket(String playerName) {
        super(null);
        this.playerName = playerName;
    }

    @Override
    public void read(PacketBuffer input) {
        this.playerName = input.readUtf();
    }

    @Override
    public void write(PacketBuffer output) {
        output.writeUtf(this.playerName);
    }

    @Override
    protected void process(Supplier context) {

    }

    @Override
    public int getId() {
        return NetworkPacketDataRegistry.C2S_CRATE.getId();
    }
}
