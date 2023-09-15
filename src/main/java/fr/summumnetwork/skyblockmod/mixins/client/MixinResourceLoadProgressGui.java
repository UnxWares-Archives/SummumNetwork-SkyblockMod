package fr.summumnetwork.skyblockmod.mixins.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.platform.GlStateManager;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientLoader;
import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.LoadingGui;
import net.minecraft.client.gui.ResourceLoadProgressGui;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.resources.IAsyncReloader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL30;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;
import java.util.Optional;
import java.util.function.Consumer;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mixin(ResourceLoadProgressGui.class)
public abstract class MixinResourceLoadProgressGui extends LoadingGui {

    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    @Final
    private IAsyncReloader reload;

    @Shadow
    @Final
    private boolean fadeIn;

    @Shadow private long fadeInStart;

    @Shadow private long fadeOutStart;

    @Shadow private float currentProgress;

    @Shadow @Final private Consumer<Optional<Throwable>> onFinish;

    private final Tessellator tessellator = Tessellator.getInstance();
    private final BufferBuilder bufferBuilder = tessellator.getBuilder();

    private final ClientManager clientManager = SkyblockMod.getClientManager();

    private float currentClientProgress = (float) this.clientManager.getClientLoader().getCurrentInitialisationProgress() / 100;

    private int scaledWidth;
    private int scaledHeight;
    private boolean isClientInitialisation = false;

    @Inject(at = @At(value = "HEAD"), method = "render(Lcom/mojang/blaze3d/matrix/MatrixStack;IIF)V", cancellable = true)
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks, CallbackInfo ci) {
        if (!this.clientManager.getClientLoader().isClientInitialized()) {
            clientManager.getClientLoader().prepareClientInitialisation();
            GLFW.glfwSetWindowTitle(this.minecraft.getWindow().getWindow(), "SummumNetwork Skyblock • Initialisation du Client");
            this.isClientInitialisation = true;
        }

        this.scaledWidth = this.minecraft.getWindow().getGuiScaledWidth();
        this.scaledHeight = this.minecraft.getWindow().getGuiScaledHeight();
        long millis = Util.getMillis();
        if (this.fadeIn && (this.reload.isApplying() || this.minecraft.screen != null) && this.fadeInStart == -1L) {
            this.fadeInStart = millis;
        }

        float f = this.fadeOutStart > -1L ? (float)(millis - this.fadeOutStart) / 1000.0F : -1.0F;
        float f1 = this.fadeInStart > -1L ? (float)(millis - this.fadeInStart) / 500.0F : -1.0F;

        GlStateManager._enableBlend();
        GlStateManager._blendFunc(GL30.GL_SRC_ALPHA, GL30.GL_ONE_MINUS_SRC_ALPHA);
        minecraft.getTextureManager().bind(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/background/game_initialisation.png"));

        bufferBuilder.begin(7, DefaultVertexFormats.POSITION_TEX);
        bufferBuilder.vertex(0, 0, 0).uv(0, 0).endVertex();
        bufferBuilder.vertex(0, scaledHeight, 0).uv(0, 1).endVertex();
        bufferBuilder.vertex(scaledWidth, scaledHeight, 0).uv(1, 1).endVertex();
        bufferBuilder.vertex(scaledWidth, 0, 0).uv(1, 0).endVertex();
        tessellator.end();

        GlStateManager._bindTexture(0);
        GlStateManager._disableBlend();

        /*Show Progression Bar*/
        float f3 = this.reload.getActualProgress();
        this.currentProgress = MathHelper.clamp(this.currentProgress * 0.95F + f3 * 0.050000012F, 0.0F, 1.0F);

        if (this.isClientInitialisation && this.clientManager.getClientLoader().getCurrentInitialisationStage() != ClientLoader.ClientInitialisationStage.LOAD_ASSETS) {
            this.currentClientProgress = MathHelper.clamp(this.currentClientProgress * 0.958F +
                    (float) this.clientManager.getClientLoader().getCurrentInitialisationProgress() / 100 * 0.050000012F, 0.0F, 1.0F);
            this.drawProgressionBar(this.currentClientProgress);
        } else {
            this.drawProgressionBar(this.currentProgress);
        }

        /*Show Text With Initialisation Stage*/
        FontRenderer.drawString(pMatrixStack, this.clientManager.getFontManager(),
                !this.clientManager.getClientLoader().getCustomStageMessage().isEmpty() ? this.clientManager.getClientLoader().getCustomStageMessage() :
                this.clientManager.getClientLoader().getCurrentInitialisationStage().getMessage(),
                scaledWidth * 3 / 0.955f - (this.clientManager.getFontManager().getWidth(this.clientManager.getClientLoader().getCurrentInitialisationStage().getMessage()) / 2),
                (scaledHeight / 0.08f) / 5 / 0.72f, 0.08f, Color.WHITE);

        /* Finish minecraft Initialisation */
        if (this.clientManager.getClientLoader().getCurrentInitialisationStage() == ClientLoader.ClientInitialisationStage.LOAD_ASSETS) {
            if (f >= 2.0F) {
                this.minecraft.setOverlay(null);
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

        ci.cancel();
    }

    private void drawProgressionBar(float progression) {
        bufferBuilder.begin(7, DefaultVertexFormats.POSITION_COLOR);
        bufferBuilder.vertex(0, scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        bufferBuilder.vertex(0, scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        bufferBuilder.vertex(scaledWidth * progression, scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        bufferBuilder.vertex(scaledWidth * progression, scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        tessellator.end();
    }
}
