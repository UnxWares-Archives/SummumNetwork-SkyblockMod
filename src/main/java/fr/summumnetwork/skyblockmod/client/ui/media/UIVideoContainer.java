package fr.summumnetwork.skyblockmod.client.ui.media;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
import fr.summumnetwork.skyblockmod.client.ui.media.players.VideoPlayer;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL11;
import uk.co.caprica.vlcj.player.base.State;

import java.awt.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public abstract class UIVideoContainer extends UIContainer {

    private final String mrl;
    private final boolean controlBlocked;
    private final boolean canSkip;

    private VideoPlayer player;
    private boolean started;
    private boolean paused;
    private boolean isLoaded;
    private int videoTexture = -1;
    private int customVolume;
    private boolean showFadeOut;

    public UIVideoContainer(ITextComponent title, double x, double y, double width, double height, String mrl, boolean controlBlocked, boolean canSkip) {
        super(title, x, y, width, height);

        this.mrl = mrl;
        this.controlBlocked = controlBlocked;
        this.canSkip = canSkip;

        this.initPlayer();
    }

    public UIVideoContainer(ITextComponent title, double width, double height, String mrl, boolean controlBlocked, boolean canSkip) {
        super(title, width, height);

        this.mrl = mrl;
        this.controlBlocked = controlBlocked;
        this.canSkip = canSkip;

        this.initPlayer();
    }

    public UIVideoContainer(ITextComponent title, String mrl, boolean controlBlocked, boolean canSkip) {
        super(title);

        this.mrl = mrl;
        this.controlBlocked = controlBlocked;
        this.canSkip = canSkip;

        this.initPlayer();
    }

    private void initPlayer() {
        final Minecraft minecraft = Minecraft.getInstance();
        minecraft.getSoundHandler().pause();

        this.player = new VideoPlayer(null, minecraft, VideoPlayer.Memory::create);
        SkyblockMod.LOGGER.info("Playing video (" + (!controlBlocked ? "not" : "") + "blocked) (" + mrl + ")");

        if (this.customVolume <= 0) player.setVolume((int) (Minecraft.getInstance().gameSettings.getSoundLevel(SoundCategory.MASTER)));
        else player.setVolume(this.customVolume);
        player.start(this.mrl);
        this.started = true;
    }

    @Override
    protected void renderContainerBackground(MatrixStack matrixStack, double x, double y, double width, double height) {
        if (!this.started) return;

        this.videoTexture = this.player.getGlTexture();

        if ((this.player.isEnded() || this.player.isStopped() || this.player.getRawPlayerState().equals(State.ERROR))
                && this.isLoaded || this.player.getRawPlayerState().equals(State.ERROR)) {
            this.closeScreen();
        }

        if (!this.player.isStopped() || !this.player.isEnded())
            this.renderVideo(matrixStack);

        if (this.paused)
            this.renderBlackBackground(matrixStack);

        if (this.canSkip)
            this.renderSkipIndication(matrixStack);

        if (SkyblockMod.DEBUG_MODE)
            this.renderDebug(matrixStack);
    }

    private void renderSkipIndication(MatrixStack stack) {
        final FontManager font = SkyblockMod.getClientManager().getFontManager();

        final float scale = 0.06f;
        final double textHeight = font.getGenericHeight();

        final float elapsedTime = (System.currentTimeMillis() - this.firstRenderTime) / 1500F;
        float alpha = this.showFadeOut ? MathHelper.clamp(1F - elapsedTime, 0F, 1F) : MathHelper.clamp(elapsedTime, 0F, 1F);

        if (alpha == 1F || alpha == 0F) {
            this.showFadeOut = !this.showFadeOut;
            this.resetFirstRenderTime();
        }

        final Color color = ColorUtils.WHITE.withAlpha(alpha);

        stack.push();
        stack.translate((double) this.width / 2, this.height, 0);

        FontRenderer.drawCenteredXString(stack, font, new TranslationTextComponent("gui.skyblockmod.media.skip").getString(), 0, -textHeight, scale, color);

        stack.pop();
    }

    private void renderDebug(MatrixStack stack) {
        final FontManager font = SkyblockMod.getClientManager().getFontManager();
        final DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss");

        final float scale = 0.05f;
        final double textHeight = font.getGenericHeight();

        stack.push();
        stack.translate(0, this.height, 0);

        FontRenderer.drawString(stack, font, String.format("State: %s", player.getRawPlayerState().name()), 0, -textHeight, scale, ColorUtils.WHITE.getColor());
        FontRenderer.drawString(stack, font, String.format("Time: %s (%s) / %s (%s)", dateFormat.format(new Date(player.getTime())), player.getTime(), dateFormat.format(new Date(player.getDuration())), player.getDuration()), 0, -textHeight * 2, scale, ColorUtils.WHITE.getColor());
        FontRenderer.drawString(stack, font, String.format("Media Duration: %s (%s)", dateFormat.format(new Date(player.getMediaInfoDuration())), player.getMediaInfoDuration()), 0, -textHeight * 3, scale, ColorUtils.WHITE.getColor());

        stack.pop();
    }

    private void renderBlackBackground(MatrixStack stack) {
        RenderSystem.enableBlend();
        UIUtils.renderColoredRect(0, 0, this.width, this.height, Color.BLACK);
        RenderSystem.disableBlend();
    }

    private void renderVideo(MatrixStack stack) {
        if (this.player.getDimensions() == null) return;

        this.renderBlackBackground(stack);

        RenderSystem.bindTexture(this.videoTexture);

        // Get video dimensions
        Dimension videoDimensions = player.getDimensions();
        double videoWidth = videoDimensions.getWidth();
        double videoHeight = videoDimensions.getHeight();

        // Calculate aspect ratios for both the screen and the video
        float screenAspectRatio = (float) width / height;
        float videoAspectRatio = (float) ((float) videoWidth / videoHeight);

        // New dimensions for rendering video texture
        int renderWidth, renderHeight;

        // If video's aspect ratio is greater than screen's, it means video's width needs to be scaled down to screen's width
        if(videoAspectRatio > screenAspectRatio) {
            renderWidth = (int) (height * videoAspectRatio);
            renderHeight = height;

        } else {
            renderWidth = width;
            renderHeight = (int) (width / videoAspectRatio);
        }

        int xOffset = (width - renderWidth) / 2; // xOffset for centering the video
        int yOffset = (height - renderHeight) / 2; // yOffset for centering the video

        RenderSystem.enableBlend();
        RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        AbstractGui.blit(stack, xOffset, yOffset, 0.0F, 0.0F, renderWidth, renderHeight, renderWidth, renderHeight);
        RenderSystem.disableBlend();

        if (!this.isLoaded && this.player.isReady()) this.isLoaded = true;
    }

    @Override
    public void closeScreen() {
        this.started = false;
        this.player.stop();
        Minecraft.getInstance().getSoundHandler().resume();
        this.player.release();

        super.closeScreen();
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean keyPressed(int pKeyCode, int pScanCode, int pModifiers) {
        if (this.canSkip && pKeyCode == GLFW.GLFW_KEY_SPACE) this.closeScreen();
        if (this.controlBlocked) return super.keyPressed(pKeyCode, pScanCode, pModifiers);

        /* SHIFT + ESC */
        if (Screen.hasShiftDown() && pKeyCode == GLFW.GLFW_KEY_ESCAPE) this.closeScreen();

        return super.keyPressed(pKeyCode, pScanCode, pModifiers);
    }

    public void setCustomVolume(int customVolume) {
        this.customVolume = customVolume;
    }
}
