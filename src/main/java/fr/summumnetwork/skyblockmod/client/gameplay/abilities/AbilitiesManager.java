package fr.summumnetwork.skyblockmod.client.gameplay.abilities;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.data.AbilitiesPacketData;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.PlayerEntity;

public class AbilitiesManager {

    public void updateAbilities(AbilitiesPacketData data){
        PlayerEntity player = Minecraft.getInstance().player;
        if (data.getFlyingSpeed() != 57820) player.abilities.setFlyingSpeed(data.getFlyingSpeed());
        SkyblockMod.LOGGER.error(data.getWalkingSpeed() + " " + player.abilities.getWalkingSpeed());
        if (data.getWalkingSpeed() != 57820) player.abilities.setWalkingSpeed(data.getWalkingSpeed());
    }
}
