package fr.summumnetwork.skyblockmod.core.network.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.HandshakeLoginPayloads;
import io.netty.util.AttributeKey;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.FMLHandshakeHandler;
import net.minecraftforge.fml.network.FMLLoginWrapper;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.util.ThreeConsumer;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class ServerHandshakeHandler {

    public static final AttributeKey<ServerHandshakeHandler> SERVER_HANDSHAKE_HANDLER = AttributeKey.valueOf(String.format("%s:serverhandshake", SkyblockMod.MOD_ID));

    public static void registerHandshake(NetworkManager manager) {
        manager.channel().attr(SERVER_HANDSHAKE_HANDLER).compareAndSet(null, new ServerHandshakeHandler(manager));
    }

    public static <MSG extends IntSupplier> BiConsumer<MSG, Supplier<NetworkEvent.Context>> biConsumerFor(ThreeConsumer<ServerHandshakeHandler, ? super MSG, ? super Supplier<NetworkEvent.Context>> consumer) {
        return (m, c) -> ThreeConsumer.bindArgs(consumer, m, c).accept(getHandshake(c));
    }

    public static <MSG extends IntSupplier> BiConsumer<MSG, Supplier<NetworkEvent.Context>> indexFirst(ThreeConsumer<ServerHandshakeHandler, MSG, Supplier<NetworkEvent.Context>> next) {
        final BiConsumer<MSG, Supplier<NetworkEvent.Context>> loginIndexedMessageSupplierBiConsumer = biConsumerFor(ServerHandshakeHandler::handleIndexedMessage);
        return loginIndexedMessageSupplierBiConsumer.andThen(biConsumerFor(next));
    }

    private static ServerHandshakeHandler getHandshake(Supplier<NetworkEvent.Context> context) {
        return context.get().attr(SERVER_HANDSHAKE_HANDLER).get();
    }

    private final NetworkManager manager;

    public ServerHandshakeHandler(NetworkManager manager) {
        this.manager = manager;
    }

    public void handleAcknowledgeLogin(HandshakeLoginPayloads.CAcknowledgeLoginPayload cAcknowledgeLoginPayload, Supplier<NetworkEvent.Context> contextSupplier) {
        contextSupplier.get().setPacketHandled(true);
    }

    public static void sendServerToClientLoginPacket(NetworkManager manager, int packetPosition) {
        final FMLHandshakeHandler handler = (FMLHandshakeHandler) manager.channel().attr(AttributeKey.valueOf("fml:handshake")).get();

        try {
            final Field loginWrapperField = FMLHandshakeHandler.class.getDeclaredField("loginWrapper");
            loginWrapperField.setAccessible(true);

            final Field privateMessageList = FMLHandshakeHandler.class.getDeclaredField("messageList");
            privateMessageList.setAccessible(true);
            final List<NetworkRegistry.LoginPayload> messageList = (List<NetworkRegistry.LoginPayload>) privateMessageList.get(handler);
            final NetworkRegistry.LoginPayload message = messageList.get(packetPosition);

            final Field privateSentMessages = FMLHandshakeHandler.class.getDeclaredField("sentMessages");
            privateSentMessages.setAccessible(true);
            final List<Integer> sentMessages = (List<Integer>) privateSentMessages.get(handler);
            sentMessages.add(packetPosition);

            final Method privateSendServerToClientLoginPacket = FMLLoginWrapper.class.getDeclaredMethod("sendServerToClientLoginPacket", ResourceLocation.class, PacketBuffer.class, int.class, NetworkManager.class);
            privateSendServerToClientLoginPacket.setAccessible(true);

            privateSendServerToClientLoginPacket.invoke(loginWrapperField.get(handler), message.getChannelName(), message.getData(), packetPosition, manager);

            SkyblockMod.LOGGER.debug("[ServerHandshakeHandler] Sent packet {} of type {}, sequence {}", packetPosition, message.getClass().getName(), packetPosition);

            final Field privatePacketPosition = FMLHandshakeHandler.class.getDeclaredField("packetPosition");
            privatePacketPosition.setAccessible(true);
            privatePacketPosition.set(handler, (int) privatePacketPosition.get(handler) + 1);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException | NoSuchFieldException e) {
            SkyblockMod.LOGGER.error("[ServerHandshakeHandler] Error while trying to send packet, sequence {}", packetPosition);
            throw new RuntimeException(e);
        }
    }

    <MSG extends IntSupplier> void handleIndexedMessage(MSG message, Supplier<NetworkEvent.Context> c) {
        SkyblockMod.LOGGER.debug("[ServerHandshakeHandler] Received client indexed message {} of type {}", message.getAsInt(), message.getClass().getName());

        final FMLHandshakeHandler fmlHandler = (FMLHandshakeHandler) c.get().attr(AttributeKey.valueOf("fml:handshake")).get();

        // Using reflection to remove the message from the sentMessages
        try {
            final Field privateSentMessages = FMLHandshakeHandler.class.getDeclaredField("sentMessages");
            privateSentMessages.setAccessible(true);

            final List<Integer> sentMessages = (List<Integer>) privateSentMessages.get(fmlHandler);

            final boolean removed = sentMessages.removeIf(i -> i == message.getAsInt());

            if (!removed) {
                SkyblockMod.LOGGER.error("[ServerHandshakeHandler] Could not find message {} in sentMessages", message.getAsInt());
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            SkyblockMod.LOGGER.error("[ServerHandshakeHandler] Could not remove message {} from sentMessages", message.getAsInt());
            throw new RuntimeException(e);
        }
    }
}
