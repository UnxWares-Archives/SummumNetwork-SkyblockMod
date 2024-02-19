package fr.summumnetwork.skyblockmod.core.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.enums.PlayerSyncState;
import fr.summumnetwork.skyblockmod.core.network.handlers.ClientHandshakeHandler;
import fr.summumnetwork.skyblockmod.core.network.handlers.ServerHandshakeHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkDirection;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

import java.util.Optional;

public class NetworkManager {

    private static final String PROTOCOL_VERSION = "1";
    public static final ResourceLocation MAIN_CHANNEL_ID = new ResourceLocation(SkyblockMod.MOD_ID, "main_network");
    public static final SimpleChannel MAIN_CHANNEL = NetworkRegistry.newSimpleChannel(
            MAIN_CHANNEL_ID,
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    public static final ResourceLocation LOGIN_CHANNEL_ID = new ResourceLocation(SkyblockMod.MOD_ID, "login_network");
    public static final SimpleChannel LOGIN_CHANNEL = NetworkRegistry.newSimpleChannel(
            LOGIN_CHANNEL_ID,
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );

    public static void registerPackets() {
        MAIN_CHANNEL.registerMessage(0, CPlayGenericPacket.class,
                        CPlayGenericPacket::encode,
                        CPlayGenericPacket::decode,
                        CPlayGenericPacket::handle,
                        Optional.of(NetworkDirection.PLAY_TO_SERVER));
        MAIN_CHANNEL.registerMessage(1, SPlayGenericPacket.class,
                        SPlayGenericPacket::encode,
                        SPlayGenericPacket::decode,
                        SPlayGenericPacket::handle,
                        Optional.of(NetworkDirection.PLAY_TO_CLIENT));

        /*
        * Login packets need to be registered manually, we can't do abstraction on it.
        * */

        LOGIN_CHANNEL.messageBuilder(HandshakeLoginPayloads.CAcknowledgeLoginPayload.class, 0, NetworkDirection.LOGIN_TO_SERVER)
                .loginIndex(HandshakeLoginPayloads.Indexed::getLoginIndex, HandshakeLoginPayloads.Indexed::setLoginIndex)
                .decoder(HandshakeLoginPayloads.CAcknowledgeLoginPayload::decode)
                .encoder(HandshakeLoginPayloads.CAcknowledgeLoginPayload::encode)
                .consumer(ServerHandshakeHandler.indexFirst(ServerHandshakeHandler::handleAcknowledgeLogin))
                .add();

        LOGIN_CHANNEL.messageBuilder(HandshakeLoginPayloads.SPlayerSyncLoginPayload.class, 1, NetworkDirection.LOGIN_TO_CLIENT)
                .loginIndex(HandshakeLoginPayloads.Indexed::getLoginIndex, HandshakeLoginPayloads.Indexed::setLoginIndex)
                .decoder(HandshakeLoginPayloads.SPlayerSyncLoginPayload::decode)
                .encoder(HandshakeLoginPayloads.SPlayerSyncLoginPayload::encode)
                .buildLoginPacketList(PlayerSyncState::generatePayloads)
                .consumer(ClientHandshakeHandler.biConsumerFor(ClientHandshakeHandler::handlePlayerSync))
                .add();
    }


}
