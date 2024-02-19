package fr.summumnetwork.skyblockmod.mixins.server.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.enums.PlayerSyncState;
import fr.summumnetwork.skyblockmod.server.gameplay.sync.PlayerSyncManager;
import io.netty.util.AttributeKey;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.PacketBuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.FMLHandshakeHandler;
import net.minecraftforge.fml.network.FMLLoginWrapper;
import net.minecraftforge.fml.network.NetworkRegistry;
import org.apache.logging.log4j.Marker;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

@Mixin(FMLHandshakeHandler.class)
public class MixinFMLHandshakeHandler {

    @Shadow private int packetPosition;

    @Shadow private List<NetworkRegistry.LoginPayload> messageList;

    @Shadow @Final
    static Marker FMLHSMARKER;

    @Shadow private List<Integer> sentMessages;

    @Shadow @Final private static FMLLoginWrapper loginWrapper;

    @Shadow @Final private NetworkManager manager;

    @Inject(at = @At(value = "HEAD"), method = "tickServer", cancellable = true, remap = false)
    public void tickServer(CallbackInfoReturnable<Boolean> cir) {
        cir.cancel();
        /*
        * Same code as in the original FMLHandshakeHandler.tickServer
        * Changing the condition to check if sentMessages as the same channel as NetworkManager.LOGIN_CHANNEL
        * If yes, simply don't send anything
        * */

        if (packetPosition < messageList.size()) {
            NetworkRegistry.LoginPayload message = messageList.get(packetPosition);

            if (message.getChannelName().equals(fr.summumnetwork.skyblockmod.core.network.NetworkManager.LOGIN_CHANNEL_ID)) {
                SkyblockMod.LOGGER.debug(FMLHSMARKER, "[MixinFMLHandshakeHandler] Skipping packet info '{}' to '{}' sequence {}", message.getMessageContext(), message.getChannelName(), packetPosition);
                final PlayerSyncManager playerSyncManager = SkyblockMod.getServerManager().getGameplayManager().getPlayerSyncManager();
                if (message.getMessageContext().startsWith("PlayerSyncState")) {
                    final int sequence = Integer.parseInt(message.getMessageContext().split("-")[1]);

                    if (sequence == PlayerSyncState.HELLO.getId()) playerSyncManager.handleHello(manager, packetPosition);
                    else if (sequence == PlayerSyncState.RETRIEVE.getId()) playerSyncManager.handleRetrievingProfile(manager, packetPosition);
                    else if (sequence == PlayerSyncState.UPDATE.getId()) playerSyncManager.handleUpdatingProfile(manager, packetPosition);
                    else if (sequence == PlayerSyncState.PRIVILEGES.getId()) playerSyncManager.handlePrivilegesValidation(manager, packetPosition);
                    else if (sequence == PlayerSyncState.SKYBLOCK_PROFILE.getId()) playerSyncManager.handleRetrievingSkyblockProfile(manager, packetPosition);
                    else if (sequence == PlayerSyncState.AUTHORIZATION.getId()) playerSyncManager.handleAuthorization(manager, packetPosition);

                }
                return;
            }

            SkyblockMod.LOGGER.debug(FMLHSMARKER, "[MixinFMLHandshakeHandler] Sending ticking packet info '{}' to '{}' sequence {}", message.getMessageContext(), message.getChannelName(), packetPosition);
            sentMessages.add(packetPosition);

            /*
            * Using Java reflection to invoke private sendServerToClientLoginPacket method
            * */

            try {
                final Method privateSendServerToClientLoginPacket = FMLLoginWrapper.class.getDeclaredMethod("sendServerToClientLoginPacket", ResourceLocation.class, PacketBuffer.class, int.class, NetworkManager.class);
                privateSendServerToClientLoginPacket.setAccessible(true);

                privateSendServerToClientLoginPacket.invoke(loginWrapper, message.getChannelName(), message.getData(), packetPosition, this.manager);
            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                SkyblockMod.LOGGER.error("[MixinFMLHandshakeHandler] Error while trying to send packet info '{}' to '{}' sequence {}", message.getMessageContext(), message.getChannelName(), packetPosition);
                throw new RuntimeException(e);
            }

            packetPosition++;
        }

        // we're done when sentMessages is empty
        if (sentMessages.isEmpty() && packetPosition >= messageList.size()-1) {
            // clear ourselves - we're done!
            this.manager.channel().attr(AttributeKey.valueOf("fml:handshake")).set(null);
            SkyblockMod.LOGGER.debug(FMLHSMARKER, "[MixinFMLHandshakeHandler] Handshake complete!");
            cir.setReturnValue(true);
            return;
        }
        cir.setReturnValue(false);
    }
}
