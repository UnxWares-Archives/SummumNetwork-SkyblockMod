package fr.summumnetwork.skyblockmod.common.network.impl.server;

import fr.summumnetwork.basemod.common.network.NetworkManager;
import fr.summumnetwork.basemod.common.network.SPlayPacket;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.abilities.AbilitiesManager;
import fr.summumnetwork.skyblockmod.common.network.data.AbilitiesPacketData;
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
        /*final AbilitiesManager abilitiesManager = SkyblockMod.getClientManager().getGameplayManager().getAbilitiesManager();
        abilitiesManager.updateAbilities(this.getData());*/
    }

    @Override
    protected int getId() {
        return NetworkManager.getPacketId(SAbilitiesPacket.class).get();
    }
}
