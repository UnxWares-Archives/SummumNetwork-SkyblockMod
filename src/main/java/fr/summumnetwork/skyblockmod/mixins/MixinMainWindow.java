package fr.summumnetwork.skyblockmod.mixins;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.MainWindow;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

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

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraft/client/MainWindow;setIcon(Ljava/io/InputStream;Ljava/io/InputStream;)V", cancellable = true)
    public void setIcon(CallbackInfo info) {
        info.cancel();

        try (InputStream iconStream = SkyblockMod.class.getResourceAsStream("/icon.png")) {
            BufferedImage image = ImageIO.read(iconStream);
            int width = image.getWidth();
            int height = image.getHeight();

            int[] pixels = image.getRGB(0, 0, width, height, null, 0, width);

            ByteBuffer iconBuffer = ByteBuffer.allocateDirect(width * height * 4);
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int pixel = pixels[y * width + x];
                    iconBuffer.putInt((pixel << 8) | ((pixel >> 24) & 0xFF));
                }
            }
            iconBuffer.flip();

            GLFWImage.Buffer icons = GLFWImage.malloc(1);
            icons.position(0).width(width).height(height).pixels(iconBuffer);
            GLFW.glfwSetWindowIcon(getWindow(), icons);

            icons.free();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
