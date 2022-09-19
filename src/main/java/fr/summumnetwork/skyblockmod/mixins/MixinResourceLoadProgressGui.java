package fr.summumnetwork.skyblockmod.mixins;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.LoadingGui;
import net.minecraft.client.gui.ResourceLoadProgressGui;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.resources.IAsyncReloader;
import net.minecraft.util.ColorHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.function.Consumer;

@Mixin(ResourceLoadProgressGui.class)
public class MixinResourceLoadProgressGui extends LoadingGui{

    @Shadow @Final private Minecraft minecraft;
    @Shadow @Final private IAsyncReloader reload;
    @Shadow @Final private Consumer<Optional<Throwable>> onFinish;
    @Shadow @Final private boolean fadeIn;
    private static ResourceLocation BACKGROUND = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/loading/start.png");
    private long fadeOutStart = -1L;
    private long fadeInStart = -1L;
    private boolean isResized;

    /*
    *
    * For dev environment use as injection point:
    *  -> "Lnet/minecraft/client/gui/ResourceLoadProgressGui;render(Lcom/mojang/blaze3d/matrix/MatrixStack;IIF)V"
    *
    * And for the production use:
    *  -> "Lnet/minecraft/client/gui/ResourceLoadProgressGui;func_230430_a_(Lcom/mojang/blaze3d/matrix/MatrixStack;IIF)V"
    *
    * */

    @Inject(at = @At(value = "HEAD"), method = "Lnet/minecraft/client/gui/ResourceLoadProgressGui;render(Lcom/mojang/blaze3d/matrix/MatrixStack;IIF)V", cancellable = true, remap = false)
    public void render(MatrixStack p_230430_1_, int p_230430_2_, int p_230430_3_, float p_230430_4_, CallbackInfo info) {
        info.cancel();

        if (!isResized) {
            GLFW.glfwSetWindowAttrib(minecraft.getWindow().getWindow(), GLFW.GLFW_RESIZABLE, GLFW.GLFW_FALSE);
            GLFW.glfwSetWindowSize(minecraft.getWindow().getWindow(), 854, 480);
            GLFW.glfwSetWindowTitle(minecraft.getWindow().getWindow(), "SummumNetwork - Chargement du jeu...");
            isResized = true;
        }

        long millis = Util.getMillis();
        this.fadeInStart = millis;
        float f1 = this.fadeInStart > -1L ? (float)(millis - this.fadeInStart) / 500.0F : -1.0F;
        float f = this.fadeOutStart > -1L ? (float)(millis - this.fadeOutStart) / 1000.0F : -1.0F;

        int i = this.minecraft.getWindow().getGuiScaledWidth();
        int j = this.minecraft.getWindow().getGuiScaledHeight();

        this.minecraft.getTextureManager().bind(BACKGROUND);
        blit(p_230430_1_, 0, 0, 0, 0, 854, 480, 435, 435);

        if (f >= 2.0F) {
            this.minecraft.setOverlay((LoadingGui)null);
        }

        if (this.fadeOutStart == -1L && this.reload.isDone() && (!this.fadeIn || f1 >= 2.0F)) {
            this.fadeOutStart = Util.getMillis(); // Moved up to guard against inf loops caused by callback
            try {
                this.reload.checkExceptions();
                this.onFinish.accept(Optional.empty());
            } catch (Throwable throwable) {
                this.onFinish.accept(Optional.of(throwable));
            }
            if (this.minecraft.screen != null) {
                this.minecraft.screen.init(this.minecraft, this.minecraft.getWindow().getGuiScaledWidth(), this.minecraft.getWindow().getGuiScaledHeight());
            }
        }
    }

    @Override
    public void render(MatrixStack p_230430_1_, int p_230430_2_, int p_230430_3_, float p_230430_4_) {

    }
}
