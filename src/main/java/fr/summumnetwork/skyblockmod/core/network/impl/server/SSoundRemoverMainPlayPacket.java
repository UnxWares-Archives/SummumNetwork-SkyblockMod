package fr.summumnetwork.skyblockmod.core.network.impl.server;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.abilities.AbilitiesManager;
import fr.summumnetwork.skyblockmod.client.gameplay.blocks.sound_remover.SoundRemoverManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.core.network.data.SoundRemoverMainPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class SSoundRemoverMainPlayPacket extends SPlayPacket<SoundRemoverMainPacketData> {

    public SSoundRemoverMainPlayPacket() {
        super(new SoundRemoverMainPacketData());
    }

    public SSoundRemoverMainPlayPacket(SoundRemoverMainPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        final SoundRemoverManager soundRemoverManager = SkyblockMod.getClientManager().getGameplayManager().getSoundRemoverManager();
        soundRemoverManager.showMainMenu(this.getData().getSoundRemoverType());
    }

    @Override
    protected int getId() {
        return NetworkPacketRegistry.S_SOUND_REMOVER_MAIN.getId();
    }
}
