package fr.summumnetwork.skyblockmod.mixins;

import net.minecraft.client.MainWindow;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MainWindow.class)
public abstract class MixinMainWindow {

    @Shadow public abstract long getWindow();

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraft/client/MainWindow;setTitle(Ljava/lang/String;)V", cancellable = true, remap = false)
    public void setTile(CallbackInfo info) {
        info.cancel();
        GLFW.glfwSetWindowTitle(getWindow(), "SummumNetwork Skyblock • " + Minecraft.getInstance().getUser().getName() + " (DEV MODE)");
    }
}
