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

    /*
     *
     * For dev environment use as injection point:
     *  -> "Lnet/minecraft/client/MainWindow;setTitle(Ljava/lang/String;)V"
     *
     * And for the production use:
     *  -> "Lnet/minecraft/client/MainWindow;func_230148_b_(Ljava/lang/String;)V"
     *
     * */

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraft/client/MainWindow;setTitle(Ljava/lang/String;)V", cancellable = true, remap = false)
    public void setTitle(CallbackInfo info) {
        info.cancel();
        GLFW.glfwSetWindowTitle(getWindow(), "SummumNetwork Skyblock • " + Minecraft.getInstance().getUser().getName() + " (DEV MODE)");
    }
}
