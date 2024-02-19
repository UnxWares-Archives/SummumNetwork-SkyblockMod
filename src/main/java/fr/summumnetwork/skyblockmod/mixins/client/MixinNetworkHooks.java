package fr.summumnetwork.skyblockmod.mixins.client;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.handlers.ClientHandshakeHandler;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.network.NetworkHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NetworkHooks.class)
public class MixinNetworkHooks {

    @Inject(at = @At(value = "TAIL"), method = "registerClientLoginChannel", remap = false)
    private synchronized static void registerClientLoginChannel(NetworkManager manager, CallbackInfo ci) {
        SkyblockMod.LOGGER.info("[NetworkHooks] Registering Custom Client Handshake Handler");
        ClientHandshakeHandler.registerHandshake(manager);
    }
}
