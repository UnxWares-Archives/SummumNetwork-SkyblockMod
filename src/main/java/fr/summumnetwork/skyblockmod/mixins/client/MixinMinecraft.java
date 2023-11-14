package fr.summumnetwork.skyblockmod.mixins.client;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mixin(Minecraft.class)
public class MixinMinecraft {

    @Inject(at = @At(value = "HEAD"), method = "allowsMultiplayer()Z", cancellable = true)
    public void allowsMultiplayer(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

    @Inject(at = @At(value = "HEAD"), method = "allowsChat()Z", cancellable = true)
    public void allowsChat(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
