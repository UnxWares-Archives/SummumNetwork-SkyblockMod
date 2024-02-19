package fr.summumnetwork.skyblockmod.core.network.impl.server;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.abilities.AbilitiesManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.core.network.data.AbilitiesPacketData;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class SAbilitiesPacket extends SPlayPacket<AbilitiesPacketData> {

    public SAbilitiesPacket() {
        super(new AbilitiesPacketData());
    }

    public SAbilitiesPacket(AbilitiesPacketData data) {
        super(data);
    }

    @Override
    protected void process(Supplier<NetworkEvent.Context> context) {
        final AbilitiesManager abilitiesManager = SkyblockMod.getClientManager().getGameplayManager().getAbilitiesManager();
        abilitiesManager.updateAbilities(this.getData());
    }

    @Override
    protected int getId() {
        return NetworkPacketRegistry.S2C_ABILITIES.getId();
    }
}
