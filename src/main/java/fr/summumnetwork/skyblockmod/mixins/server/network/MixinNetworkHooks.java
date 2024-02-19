package fr.summumnetwork.skyblockmod.mixins.server.network;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.handlers.ServerHandshakeHandler;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.CHandshakePacket;
import net.minecraftforge.fml.network.NetworkHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NetworkHooks.class)
public class MixinNetworkHooks {

    @Inject(at = @At(value = "TAIL"), method = "registerServerLoginChannel", remap = false)
    private static void registerServerLoginChannel(NetworkManager manager, CHandshakePacket handshakePacket, CallbackInfo ci) {
        SkyblockMod.LOGGER.info("[NetworkHooks] Registering Custom Server Handshake Handler");
        ServerHandshakeHandler.registerHandshake(manager);
    }
}
