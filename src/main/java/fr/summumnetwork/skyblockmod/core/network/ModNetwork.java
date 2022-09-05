package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.client.CTestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.STestPacket;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkDirection;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

import java.util.Optional;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class ModNetwork {

    public static final String NETWORK_VERSION = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
      new ResourceLocation(SkyblockMod.MOD_ID, "network"), () -> NETWORK_VERSION,
      version -> version.equals(NETWORK_VERSION), version -> version.equals(NETWORK_VERSION));

    public static void init() {
        int index = 0;

        CHANNEL.registerMessage(index, CTestPacket.class, CTestPacket::encode, CTestPacket::decode, CTestPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        CHANNEL.registerMessage(++index, STestPacket.class, STestPacket::encode, STestPacket::decode, STestPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }

}
