package fr.summumnetwork.skyblockmod.core.network.impl.s2c;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.abilities.AbilitiesManager;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.core.network.NetworkPacketRegistry;
import fr.summumnetwork.skyblockmod.core.network.S2CPacket;
import fr.summumnetwork.skyblockmod.core.network.data.AbilitiesPacketData;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.function.Supplier;

public class S2CAbilitiesPacket extends S2CPacket<AbilitiesPacketData> {

    public S2CAbilitiesPacket() {
        super(new AbilitiesPacketData());
    }

    public S2CAbilitiesPacket(AbilitiesPacketData data) {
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
