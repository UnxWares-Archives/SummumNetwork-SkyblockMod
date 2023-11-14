package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkDirection;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

import java.util.Optional;

public class NetworkManager {

    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel MAIN_CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(SkyblockMod.MOD_ID, "main_network"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void registerPackets() {
        MAIN_CHANNEL.registerMessage(0, C2SGenericPacket.class,
                        C2SGenericPacket::encode,
                        C2SGenericPacket::decode,
                        C2SGenericPacket::handle,
                        Optional.of(NetworkDirection.PLAY_TO_SERVER));
        MAIN_CHANNEL.registerMessage(1, S2CGenericPacket.class,
                        S2CGenericPacket::encode,
                        S2CGenericPacket::decode,
                        S2CGenericPacket::handle,
                        Optional.of(NetworkDirection.PLAY_TO_CLIENT));
    }


}
