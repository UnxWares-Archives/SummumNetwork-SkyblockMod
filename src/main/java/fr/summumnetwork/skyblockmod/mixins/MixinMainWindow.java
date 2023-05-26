package fr.summumnetwork.skyblockmod.mixins;

import fr.summumnetwork.skyblockmod.SkyblockMod;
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

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraft/client/MainWindow;setTitle(Ljava/lang/String;)V", cancellable = true)
    public void setTitle(CallbackInfo info) {
        info.cancel();
        String windowTitle;

        if (SkyblockMod.DEBUG_MODE) windowTitle = "SummumNetwork Skyblock • " + Minecraft.getInstance().getUser().getName() + " (DEBUG MODE)";
        else windowTitle = "SummumNetwork Skyblock • " + Minecraft.getInstance().getUser().getName() + " ";

        GLFW.glfwSetWindowTitle(getWindow(), windowTitle);
    }
}
