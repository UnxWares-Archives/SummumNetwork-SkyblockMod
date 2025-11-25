package fr.summumnetwork.skyblockmod.mixins.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.basemod.client.ClientProxy;
import fr.summumnetwork.basemod.client.ui.UITexture;
import fr.summumnetwork.basemod.client.ui.font.FontManager;
import fr.summumnetwork.basemod.client.ui.font.FontRenderer;
import fr.summumnetwork.basemod.client.ui.utils.UIUtils;
import fr.summumnetwork.basemod.common.utils.ColorUtils;
import fr.summumnetwork.skyblockmod.SkyblockConstants;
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
import net.minecraft.util.text.TranslationTextComponent;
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

    @Shadow @Final private IAsyncReloader reload;

    @Shadow @Final private Minecraft minecraft;

    @Shadow @Final private Consumer<Optional<Throwable>> onFinish;

    @Unique
    private static final UITexture skyblockMod$LOADER = new UITexture(new ResourceLocation(SkyblockConstants.MOD_ID, "textures/gui/components/misc/loaders/bootstrap_loader.png"), 74, 148);

    @Shadow private float currentProgress;
    @Unique
    private int skyblockMod$elapsedTicks = 0;
    @Unique
    private int skyblockMod$animationFrame = 0;

    @Inject(at = @At(value = "HEAD"), method = "render", cancellable = true)
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks, CallbackInfo ci) {
        final int scaledWidth = this.minecraft.getWindow().getGuiScaledWidth();
        final int scaledHeight = this.minecraft.getWindow().getGuiScaledHeight();

        this.currentProgress = MathHelper.clamp(this.currentProgress * 0.95F + this.reload.getActualProgress() * 0.050000012F, 0.0F, 1.0F);

        UIUtils.renderTexturedRect(new UITexture(new ResourceLocation(SkyblockConstants.MOD_ID, "textures/gui/background/bootstrap.png"), 1920, 1080),
                0, 0, scaledWidth, scaledHeight);

        if (ClientProxy.fontManager != null) {
            final FontManager font = ClientProxy.fontManager;
            final float textScale = 0.09f;

            final String primaryText = new TranslationTextComponent("gui.skyblockmod.bootstrap.progress").getString();

            UIUtils.renderTexturedRect(new UITexture(new ResourceLocation(SkyblockConstants.MOD_ID, "icon.png"), 1000, 1000),
                    ((double) scaledWidth / 2) - 25,
                    ((double) scaledHeight / 2) - (font.getTextHeight(primaryText) * textScale) - 50, 50, 50);

            FontRenderer.drawCenteredXString(pMatrixStack, font, primaryText,
                    ((double) scaledWidth / 2),
                    ((double) scaledHeight / 2), textScale, ColorUtils.WHITE.getColor());

            final double middleBarY = ((double) scaledHeight / 2) + font.getTextHeight(primaryText) * textScale + 2.5;
            final double middleBarHeight = 1;
            UIUtils.renderColoredRect(((double) scaledWidth / 2) - ((double) font.getTextWidth(primaryText) / 2 * textScale) - 10,
                    middleBarY, (font.getTextWidth(primaryText) * textScale) + 20, middleBarHeight, ColorUtils.WHITE.getColor());

            if (this.skyblockMod$elapsedTicks % 30 == 0) {
                if (this.skyblockMod$animationFrame >= 4) this.skyblockMod$animationFrame = 0;
                else this.skyblockMod$animationFrame++;
            }

            int xOffset = 32 * this.skyblockMod$animationFrame;

            pMatrixStack.pushPose();
            pMatrixStack.scale(0.5f, 0.5f, 0.5f);

            UIUtils.renderTexturedRect(skyblockMod$LOADER, ((double) scaledWidth / 2) - 37,
                    ((double) scaledHeight / 2) + 55, 74, 20, 0f, xOffset, 74, 20, 1f);

            pMatrixStack.popPose();

            final String percentString = String.format("%s%%", Math.round(this.currentProgress * 100));
            FontRenderer.drawString(pMatrixStack, font, percentString, 0, (scaledHeight - 2.5 - (font.getTextHeight(percentString) * 0.06f)), 0.06f, ColorUtils.WHITE.getColor());
        }


        if (this.reload.isDone()) {
            this.minecraft.setOverlay((LoadingGui)null);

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

        this.skyblockMod$elapsedTicks++;
        ci.cancel();
    }

    @Unique
    private void skyblockMod$drawProgressionBar(float progression) {
        final int scaledWidth = this.minecraft.getWindow().getGuiScaledWidth();
        final int scaledHeight = this.minecraft.getWindow().getGuiScaledHeight();

        final Tessellator tessellator = Tessellator.getInstance();
        final BufferBuilder builder = tessellator.getBuilder();

        builder.begin(7, DefaultVertexFormats.POSITION_COLOR);
        builder.vertex(0, scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        builder.vertex(0, scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        builder.vertex(scaledWidth * progression, scaledHeight, 0).color(184, 65, 45, 255).endVertex();
        builder.vertex(scaledWidth * progression, scaledHeight - 2.5, 0).color(184, 65, 45, 255).endVertex();
        builder.end();
    }
}


