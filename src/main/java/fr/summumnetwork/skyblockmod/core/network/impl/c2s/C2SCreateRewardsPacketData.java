package fr.summumnetwork.skyblockmod.core.network.impl.c2s;

import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import fr.summumnetwork.skyblockmod.core.network.C2SPacketData;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketDataRegistry;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class C2SCreateRewardsPacketData extends C2SPacketData {

    private String playerName;

    public C2SCreateRewardsPacketData() {}

    public C2SCreateRewardsPacketData(String playerName) {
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
    public void process(Supplier<NetworkEvent.Context> context) {
        CrateTile.getRewards(this.playerName);
    }

    @Override
    public int getId() {
        return NetworkPacketDataRegistry.C2S_CRATE.getId();
    }
}
