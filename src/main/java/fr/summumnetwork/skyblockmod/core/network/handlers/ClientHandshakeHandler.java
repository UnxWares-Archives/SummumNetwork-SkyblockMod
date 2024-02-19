package fr.summumnetwork.skyblockmod.core.network.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.HandshakeLoginPayloads;
import io.netty.util.AttributeKey;
import net.minecraft.client.gui.screen.ConnectingScreen;
import net.minecraft.network.NetworkManager;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.network.NetworkEvent;
import net.minecraftforge.fml.util.ThreeConsumer;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.BiConsumer;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class ClientHandshakeHandler {

    public static final AttributeKey<ClientHandshakeHandler> CLIENT_HANDSHAKE_HANDLER = AttributeKey.valueOf(String.format("%s:clienthandshake", SkyblockMod.MOD_ID));

    public static void registerHandshake(NetworkManager manager) {
        manager.channel().attr(CLIENT_HANDSHAKE_HANDLER).compareAndSet(null, new ClientHandshakeHandler(manager));
    }

    public static <MSG extends IntSupplier> BiConsumer<MSG, Supplier<NetworkEvent.Context>> biConsumerFor(ThreeConsumer<ClientHandshakeHandler, ? super MSG, ? super Supplier<NetworkEvent.Context>> consumer) {
        return (m, c) -> ThreeConsumer.bindArgs(consumer, m, c).accept(getHandshake(c));
    }

    private static ClientHandshakeHandler getHandshake(Supplier<NetworkEvent.Context> context) {
        return context.get().attr(CLIENT_HANDSHAKE_HANDLER).get();
    }

    private final NetworkManager manager;

    public ClientHandshakeHandler(NetworkManager manager) {
        this.manager = manager;
    }

    public void handlePlayerSync(HandshakeLoginPayloads.SPlayerSyncLoginPayload sPlayerSyncLoginPayload, Supplier<NetworkEvent.Context> context) {
        System.out.println("Received a player sync: " + sPlayerSyncLoginPayload.getStep());

        this.updateConnectingScreenState(sPlayerSyncLoginPayload.getStep().getDisplay());

        context.get().enqueueWork(() -> {
            fr.summumnetwork.skyblockmod.core.network.NetworkManager.LOGIN_CHANNEL.reply(
                    new HandshakeLoginPayloads.CAcknowledgeLoginPayload(HandshakeLoginPayloads.CAcknowledgeLoginPayload.AcknowledgeType.NOTHING), context.get());
        });

        context.get().setPacketHandled(true);
    }

    private void updateConnectingScreenState(ITextComponent message) {
        final ConnectingScreen screen = SkyblockMod.getClientManager().getGameplayManager().getConnectingScreen();
        
        try {
            final Method privateUpdateStatus = ConnectingScreen.class.getDeclaredMethod("func_209514_a", ITextComponent.class);
            privateUpdateStatus.setAccessible(true);
            privateUpdateStatus.invoke(screen, message);
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
