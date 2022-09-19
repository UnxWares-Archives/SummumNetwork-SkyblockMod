package fr.summumnetwork.skyblockmod.mixins;

import net.minecraft.client.MainWindow;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ResourceLoadProgressGui;
import net.minecraftforge.fml.client.EarlyLoaderGUI;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

@Mixin(EarlyLoaderGUI.class)
public class MixinEarlyLoaderGUI {

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraftforge/fml/client/EarlyLoaderGUI;setupMatrix()V", cancellable = true, remap = false)
    protected void onSetupMatrix(CallbackInfo info) {
        info.cancel();
    }

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraftforge/fml/client/EarlyLoaderGUI;renderTick()V", cancellable = true, remap = false)
    protected void onRenderTick(CallbackInfo info) {
        info.cancel();
    }

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraftforge/fml/client/EarlyLoaderGUI;renderBackground()V", cancellable = true, remap = false)
    protected void onBackgroundRender(CallbackInfo info) {
        info.cancel();
    }

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraftforge/fml/client/EarlyLoaderGUI;renderMessage(Ljava/lang/String;[FIF)V", cancellable = true, remap = false)
    protected void onMessageRender(CallbackInfo info) {
        info.cancel();
    }

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraftforge/fml/client/EarlyLoaderGUI;renderMemoryInfo()V", cancellable = true, remap = false)
    protected void onMemoryRender(CallbackInfo info) {
        info.cancel();
    }

}
