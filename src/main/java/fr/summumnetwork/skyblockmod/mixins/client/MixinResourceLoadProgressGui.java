package fr.summumnetwork.skyblockmod.mixins.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientBootstrap;
import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
import fr.summumnetwork.skyblockmod.client.ui.media.impl.MainMenuVideoContainer;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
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
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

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

    @Shadow
    private long fadeInStart;

    @Shadow
    private long fadeOutStart;

    @Shadow
    private float currentProgress;

    @Shadow
    @Final
    private Consumer<Optional<Throwable>> onFinish;

    @Unique
    private final Tessellator skyblockMod$tessellator = Tessellator.getInstance();
    @Unique
    private final BufferBuilder skyblockMod$bufferBuilder = skyblockMod$tessellator.getBuilder();

    @Unique
    private final ClientManager skyblockMod$clientManager = SkyblockMod.getClientManager();

    @Unique
    private int skyblockMod$scaledWidth;
    @Unique
    private int skyblockMod$scaledHeight;
    @Unique
    private boolean skyblockMod$isClientInitialisation = false;

    @Inject(at = @At(value = "HEAD"), method = "render(Lcom/mojang/blaze3d/matrix/MatrixStack;IIF)V", cancellable = true)
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks, CallbackInfo ci) {
        this.skyblockMod$scaledWidth = this.minecraft.getWindow().getGuiScaledWidth();
        this.skyblockMod$scaledHeight = this.minecraft.getWindow().getGuiScaledHeight();
        long millis = Util.getMillis();
        if (this.fadeIn && (this.reload.isApplying() || this.minecraft.screen != null) && this.fadeInStart == -1L) {
            this.fadeInStart = millis;
        }

        float f = this.fadeOutStart > -1L ? (float) (millis - this.fadeOutStart) / 1000.0F : -1.0F;
        float f1 = this.fadeInStart > -1L ? (float) (millis - this.fadeInStart) / 500.0F : -1.0F;

        UIUtils.renderTexturedRect(new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/background/game_initialisation.png"), 1920, 1080),
                0, 0, this.skyblockMod$scaledWidth, this.skyblockMod$scaledHeight);

        float f3 = this.reload.getActualProgress();
        this.currentProgress = MathHelper.clamp(this.currentProgress * 0.95F + f3 * 0.050000012F, 0.0F, 1.0F);

        /* Render Progression */
        this.skyblockMod$drawProgressionBar(this.currentProgress);

        /* PREPARE CLIENT BOOTSTRAP */
        if (!this.skyblockMod$clientManager.getClientBootstrap().isClientInitialized() && !this.skyblockMod$isClientInitialisation) {
            this.skyblockMod$isClientInitialisation = true;
            this.skyblockMod$clientManager.getClientBootstrap().bootstrapRender();
        }

        /* Draw Status Text */
        if (this.skyblockMod$clientManager.getFontManager() != null) {
            /* RENDER PRIMARY TEXT */
            pMatrixStack.pushPose();
            pMatrixStack.translate((double) this.skyblockMod$scaledWidth / 2, this.skyblockMod$scaledHeight / 1.8, 0);

            FontRenderer.drawCenteredXString(pMatrixStack, this.skyblockMod$clientManager.getFontManager(),
                    this.skyblockMod$clientManager.getClientBootstrap().getCurrentStep() == null ?
                            ClientBootstrap.Step.PREPARE.getText().getString() : this.skyblockMod$clientManager.getClientBootstrap().getCurrentStep().getText().getString(),
                    0, 0, 0.09f, ColorUtils.WHITE.getColor());
            pMatrixStack.popPose();

            /* RENDER SECONDARY TEXT */
            pMatrixStack.pushPose();
            pMatrixStack.translate((double) this.skyblockMod$scaledWidth / 2, this.skyblockMod$scaledHeight / 1.6, 0);
            FontRenderer.drawCenteredXString(pMatrixStack, this.skyblockMod$clientManager.getFontManager(),
                    this.skyblockMod$clientManager.getClientBootstrap().getCurrentStep() == null ?
                            "" : this.skyblockMod$clientManager.getClientBootstrap().getCurrentStepInformation(),
                    0, 0, 0.06f, ColorUtils.WHITE.getColor());
            pMatrixStack.popPose();
        }

        /* Finish minecraft Initialisation */
        if (this.skyblockMod$clientManager.getClientBootstrap().isClientInitialized() && this.reload.isDone()) {
            this.minecraft.setOverlay(null);

            try {
                this.reload.checkExceptions();
                this.onFinish.accept(Optional.empty());
            } catch (Throwable throwable) {
                this.onFinish.accept(Optional.of(throwable));
            }

            if (this.skyblockMod$clientManager.getClientBootstrap().isPlayMainMenuVideo()) {
                this.skyblockMod$clientManager.getClientBootstrap().setPlayMainMenuVideo(false);
                this.minecraft.setScreen(new MainMenuVideoContainer());
            }

            if (this.minecraft.screen != null) {
                this.minecraft.screen.init(this.minecraft, this.minecraft.getWindow().getGuiScaledWidth(), this.minecraft.getWindow().getGuiScaledHeight());
            }
        }

        ci.cancel();
    }

    @Unique
    private void skyblockMod$drawProgressionBar(float progression) {
        skyblockMod$bufferBuilder.begin(7, DefaultVertexFormats.POSITION_COLOR);
        skyblockMod$bufferBuilder.vertex(0, skyblockMod$scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$bufferBuilder.vertex(0, skyblockMod$scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$bufferBuilder.vertex(skyblockMod$scaledWidth * progression, skyblockMod$scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$bufferBuilder.vertex(skyblockMod$scaledWidth * progression, skyblockMod$scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$tessellator.end();
    }
}
