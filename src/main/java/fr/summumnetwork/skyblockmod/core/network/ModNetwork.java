package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.client.CGetCrateRewardsPacket;
import fr.summumnetwork.skyblockmod.core.network.client.CTestPacket;
import fr.summumnetwork.skyblockmod.core.network.client.radio.CRadioListRequestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.SOpenCratePacket;
import fr.summumnetwork.skyblockmod.core.network.server.SPlayerPacket;
import fr.summumnetwork.skyblockmod.core.network.server.STestPacket;
import fr.summumnetwork.skyblockmod.core.network.server.radio.SRadioVotePacket;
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
        CHANNEL.registerMessage(0, CTestPacket.class, CTestPacket::encode, CTestPacket::decode, CTestPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        CHANNEL.registerMessage(1, STestPacket.class, STestPacket::encode, STestPacket::decode, STestPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        //Radio Packets
        CHANNEL.registerMessage(2, SRadioVotePacket.class, SRadioVotePacket::encode, SRadioVotePacket::decode, SRadioVotePacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(3, CRadioListRequestPacket.class, CRadioListRequestPacket::encode, CRadioListRequestPacket::decode, CRadioListRequestPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
        CHANNEL.registerMessage(4, SPlayerPacket.class, SPlayerPacket::encode, SPlayerPacket::decode, SPlayerPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        //Crate Packets
        CHANNEL.registerMessage(5, SOpenCratePacket.class, SOpenCratePacket::encode, SOpenCratePacket::decode, SOpenCratePacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(6, CGetCrateRewardsPacket.class, CGetCrateRewardsPacket::encode, CGetCrateRewardsPacket::decode, CGetCrateRewardsPacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));

    }
}
