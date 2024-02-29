package fr.summumnetwork.skyblockmod.mixins.client;

import fr.summumnetwork.skyblockmod.client.ui.gui.containers.CustomMainMenuGui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mixin(MainMenuScreen.class)
public abstract class MixinMainMenuScreen extends Screen {

    protected MixinMainMenuScreen(ITextComponent pTitle) {
        super(pTitle);
    }

    @Inject(at = @At(value = "TAIL"), method = "init", cancellable = true)
    public void init(CallbackInfo ci) {
        Minecraft.getInstance().displayGuiScreen(new CustomMainMenuGui());

        ci.cancel();
    }
}
