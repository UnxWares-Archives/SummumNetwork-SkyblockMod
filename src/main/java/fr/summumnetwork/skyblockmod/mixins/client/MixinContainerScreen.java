package fr.summumnetwork.skyblockmod.mixins.client;

import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.inventory.container.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mixin(ContainerScreen.class)
public abstract class MixinContainerScreen {

    @Inject(at = @At("HEAD"), method = "isSlotSelected", cancellable = true)
    public void isSlotSelected(Slot slot, double mouseX, double mouseY, CallbackInfoReturnable<Boolean> cir) {
        if (slot instanceof ConvertContainer.ConvertSlot) {
            ConvertContainer.ConvertSlot convertSlot = (ConvertContainer.ConvertSlot) slot;

            /*cir.setReturnValue(this.isPointInRegion(convertSlot.xPos, convertSlot.yPos, convertSlot.getWidth(), convertSlot.getHeight(), mouseX, mouseY));*/
        }
    }


    @Shadow protected abstract boolean isPointInRegion(int p_195359_1_, int p_195359_2_, int p_195359_3_, int p_195359_4_, double p_195359_5_, double p_195359_7_);
}
