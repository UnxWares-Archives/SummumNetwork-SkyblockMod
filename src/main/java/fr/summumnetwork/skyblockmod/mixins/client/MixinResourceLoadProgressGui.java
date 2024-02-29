package fr.summumnetwork.skyblockmod.mixins.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientBootstrap;
import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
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
    private Minecraft mc;

    @Shadow
    @Final
    private IAsyncReloader asyncReloader;

    @Shadow
    @Final
    private boolean reloading;

    @Shadow
    private long fadeInStart;

    @Shadow
    private long fadeOutStart;

    @Shadow
    private float progress;

    @Shadow
    @Final
    private Consumer<Optional<Throwable>> completedCallback;

    @Unique
    private final Tessellator skyblockMod$tessellator = Tessellator.getInstance();
    @Unique
    private final BufferBuilder skyblockMod$bufferBuilder = skyblockMod$tessellator.getBuffer();

    @Unique
    private final ClientManager skyblockMod$clientManager = SkyblockMod.getClientManager();

    @Unique
    private static final UITexture skyblockMod$LOADER = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/misc/loaders/bootstrap_loader.png"), 74, 148);

    @Unique
    private int skyblockMod$scaledWidth, skyblockMod$scaledHeight;
    @Unique
    private boolean skyblockMod$isClientInitialisation = false;
    @Unique
    private int skyblockMod$elapsedTicks, skyblockMod$animationFrame;

    @Inject(at = @At(value = "HEAD"), method = "render(Lcom/mojang/blaze3d/matrix/MatrixStack;IIF)V", cancellable = true)
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks, CallbackInfo ci) {
        this.skyblockMod$scaledWidth = this.mc.getMainWindow().getScaledWidth();
        this.skyblockMod$scaledHeight = this.mc.getMainWindow().getScaledHeight();
        long millis = Util.milliTime();
        if (this.reloading && (this.asyncReloader.asyncPartDone() || this.mc.currentScreen != null) && this.fadeInStart == -1L) {
            this.fadeInStart = millis;
        }

        float f = this.fadeOutStart > -1L ? (float) (millis - this.fadeOutStart) / 1000.0F : -1.0F;
        float f1 = this.fadeInStart > -1L ? (float) (millis - this.fadeInStart) / 500.0F : -1.0F;

        UIUtils.renderTexturedRect(new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/background/bootstrap.png"), 1920, 1080),
                0, 0, this.skyblockMod$scaledWidth, this.skyblockMod$scaledHeight);

        float f3 = this.asyncReloader.estimateExecutionSpeed();
        this.progress = MathHelper.clamp(this.progress * 0.95F + f3 * 0.050000012F, 0.0F, 1.0F);

        /* Render Progression */
        this.skyblockMod$drawProgressionBar(this.progress);

        /* PREPARE CLIENT BOOTSTRAP */
        if (!this.skyblockMod$clientManager.getClientBootstrap().isClientInitialized() && !this.skyblockMod$isClientInitialisation) {
            this.skyblockMod$isClientInitialisation = true;
            this.skyblockMod$clientManager.getClientBootstrap().bootstrapRender();
        }

        /* Draw Content */
        if (this.skyblockMod$clientManager.getFontManager() != null) {
            final FontManager font = this.skyblockMod$clientManager.getFontManager();
            final float textScale = 0.09f;

            final String primaryText = this.skyblockMod$clientManager.getClientBootstrap().getCurrentStep() == null ?
                    ClientBootstrap.Step.PREPARE.getText().getString() : this.skyblockMod$clientManager.getClientBootstrap().getCurrentStep().getText().getString();

            final String secondaryText = this.skyblockMod$clientManager.getClientBootstrap().getCurrentStep() == null ?
                    "" : this.skyblockMod$clientManager.getClientBootstrap().getCurrentStepInformation();

            UIUtils.renderTexturedRect(new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "icon.png"), 1000, 1000),
                    ((double) this.skyblockMod$scaledWidth / 2) - 25,
                    ((double) this.skyblockMod$scaledHeight / 2) - (font.getTextHeight(primaryText) * textScale) - 50, 50, 50);

            FontRenderer.drawCenteredXString(pMatrixStack, font, primaryText,
                    ((double) this.skyblockMod$scaledWidth / 2) / textScale,
                    ((double) this.skyblockMod$scaledHeight / 2) / textScale, textScale, ColorUtils.WHITE.getColor());

            final double middleBarY = ((double) this.skyblockMod$scaledHeight / 2) + font.getTextHeight(primaryText) * textScale + 2.5;
            final double middleBarHeight = 1;
            UIUtils.renderColoredRect(((double) this.skyblockMod$scaledWidth / 2) - ((double) font.getTextWidth(primaryText) / 2 * textScale) - 10,
                    middleBarY, (font.getTextWidth(primaryText) * textScale) + 20, middleBarHeight, ColorUtils.WHITE.getColor());

            final float secondaryTextScale = textScale - 0.02f;
            FontRenderer.drawCenteredXString(pMatrixStack, font, secondaryText,
                    ((double) this.skyblockMod$scaledWidth / 2) / secondaryTextScale,
                    ((double) this.skyblockMod$scaledHeight / 2) / secondaryTextScale +
                            (font.getTextHeight(secondaryText) * secondaryTextScale + middleBarY + middleBarHeight + 1) + 100, secondaryTextScale, ColorUtils.WHITE.getColor());

            if (this.skyblockMod$elapsedTicks % 30 == 0) {
                if (this.skyblockMod$animationFrame >= 4) this.skyblockMod$animationFrame = 0;
                else this.skyblockMod$animationFrame++;
            }

            int xOffset = 32 * this.skyblockMod$animationFrame;

            pMatrixStack.push();
            pMatrixStack.scale(0.5f, 0.5f, 0.5f);

            UIUtils.renderTexturedRect(skyblockMod$LOADER, ((double) this.skyblockMod$scaledWidth / 2) - 37,
                    ((double) this.skyblockMod$scaledHeight / 2) + 55, 74, 20, 0f, xOffset, 74, 20, 1f);

            pMatrixStack.pop();

            final String percentString = String.format("%s%%", Math.round(this.progress * 100));
            FontRenderer.drawString(pMatrixStack, font, percentString, 0, (this.skyblockMod$scaledHeight - 2.5 - (font.getTextHeight(percentString) * secondaryTextScale)) / secondaryTextScale, secondaryTextScale, ColorUtils.WHITE.getColor());
        }

        /* Finish minecraft Initialisation */
        if (this.skyblockMod$clientManager.getClientBootstrap().isClientInitialized() && this.asyncReloader.fullyDone()) {
            this.mc.setLoadingGui(null);

            try {
                this.asyncReloader.join();
                this.completedCallback.accept(Optional.empty());
            } catch (Throwable throwable) {
                this.completedCallback.accept(Optional.of(throwable));
            }

            if (!this.skyblockMod$clientManager.getClientBootstrap().isClientResourceLoadingFinished()) {
                this.skyblockMod$clientManager.getClientBootstrap().finishResourceLoading();
            }

            if (this.mc.currentScreen != null) {
                this.mc.currentScreen.init(this.mc, this.mc.getMainWindow().getScaledWidth(), this.mc.getMainWindow().getScaledHeight());
            }
        }

        this.skyblockMod$elapsedTicks++;
        ci.cancel();
    }

    @Unique
    private void skyblockMod$drawProgressionBar(float progression) {
        skyblockMod$bufferBuilder.begin(7, DefaultVertexFormats.POSITION_COLOR);
        skyblockMod$bufferBuilder.pos(0, skyblockMod$scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$bufferBuilder.pos(0, skyblockMod$scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$bufferBuilder.pos(skyblockMod$scaledWidth * progression, skyblockMod$scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$bufferBuilder.pos(skyblockMod$scaledWidth * progression, skyblockMod$scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        skyblockMod$tessellator.draw();
    }
}
