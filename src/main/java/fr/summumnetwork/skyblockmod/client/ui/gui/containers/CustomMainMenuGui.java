package fr.summumnetwork.skyblockmod.client.ui.gui.containers;

import aurelienribon.tweenengine.Tween;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.animation.UIAnimationType;
import fr.summumnetwork.skyblockmod.client.ui.animation.UIAnimator;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TooltipComponent;
import fr.summumnetwork.skyblockmod.client.ui.utils.AtlasTextures;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.utils.DesktopUtils;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.OptionsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ServerListScreen;
import net.minecraft.client.gui.screen.WorldSelectionScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TranslationTextComponent;

public class CustomMainMenuGui extends UIContainer {

    private static final UITexture BACKGROUND = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/background/main_menu.png"), 1920, 1080);

    private final UIAnimator animator;

    private TexturedComponent closeButton;
    private boolean showAnimation;

    public CustomMainMenuGui() {
        super(new TranslationTextComponent("narrator.screen.title"));

        this.animator = new UIAnimator(1f);
        this.showAnimation = true;
    }

    @Override
    protected void initContainer() {
        final Minecraft mc = Minecraft.getInstance();

        final TexturedComponent icon = new TexturedComponent(this.getNode(), 0, -350, 280, 280,
                new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "icon.png"), 1000, 1000));
        final TooltipComponent iconTooltip = new TooltipComponent(this.getNode(), 0.038f, new ITextComponent[]{
                //TODO SERVER PING AND MOTD
                new TranslationTextComponent("gui.skyblockmod.main_menu.tooltip.status", "§l165/450"),
                new StringTextComponent("Nouvelle mise à jour - Zombie"),
                new StringTextComponent("Halloween s'invite sur SummumNetwork")
        });
        iconTooltip.setCenterText(true);
        icon.addChildren(iconTooltip);

        final TexturedComponent joinButton = new TexturedComponent(this.getNode(), 0, -200, 519, 124, AtlasTextures.BUTTONS, 2, 2, 519, 124);
        joinButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            final ServerData serverData = new ServerData("SummumNetwork", "", false);
            if (Screen.hasShiftDown() && SkyblockMod.DEBUG_MODE) mc.displayGuiScreen(new ServerListScreen(this, (b) -> {
                if (b) SkyblockMod.getClientManager().getGameplayManager().joinServer(serverData);
                else mc.displayGuiScreen(this);
            }, serverData));
            else SkyblockMod.getClientManager().getGameplayManager().joinServer();
        });

        final TexturedComponent webButton = new TexturedComponent(this.getNode(), 0, -82, 94, 94, AtlasTextures.BUTTONS, 715, 32, 94, 94);
        webButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            DesktopUtils.openWeblink("https://www.summum-network.net");
        });

        final TexturedComponent radioButton = new TexturedComponent(this.getNode(), -212.5, -82, 94, 94, AtlasTextures.BUTTONS, 523, 32, 94, 94);

        final TexturedComponent settingsButton = new TexturedComponent(this.getNode(), 212.5, -82, 94, 94, AtlasTextures.BUTTONS, 619, 32, 94, 94);
        settingsButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            mc.displayGuiScreen(new OptionsScreen(this, mc.gameSettings));
        });

        this.closeButton = new TexturedComponent(this.getNode(), -22, 15, 58, 59, AtlasTextures.BUTTONS, 811, 67, 58, 59);
        this.closeButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            mc.shutdown();
        });
        this.closeButton.setCustomAlpha(0f);

        final TextComponent modCopyright = new TextComponent(this.getNode(), 0, -10,
                new TranslationTextComponent("gui.skyblockmod.copyright.mod").getString(), 0.04f, ColorUtils.WHITE.getColor());
        modCopyright.setCustomAlpha(0f);

        final TextComponent mcCopyright = new TextComponent(this.getNode(), 0, -2.5,
                new TranslationTextComponent("gui.skyblockmod.copyright.mc").getString(), 0.04f, ColorUtils.WHITE.getColor());
        mcCopyright.setCustomAlpha(0f);

        final TooltipComponent creditTooltip = new TooltipComponent(this.getNode(), 0.038f, new ITextComponent[]{
                new TranslationTextComponent("gui.skyblockmod.main_menu.tooltip.credits")
        });
        creditTooltip.setCenterText(true);
        modCopyright.addChildren(creditTooltip);
        mcCopyright.addChildren(creditTooltip);

        /* Animation */

        animator.parallel()
                .push(Tween.set(icon, UIAnimationType.POSITION_Y).target(350))
                .push(Tween.set(joinButton, UIAnimationType.POSITION_Y).target(200))
                .push(Tween.set(radioButton, UIAnimationType.POSITION_Y).target(82))
                .push(Tween.set(webButton, UIAnimationType.POSITION_Y).target(82))
                .push(Tween.set(settingsButton, UIAnimationType.POSITION_Y).target(82))

                .push(Tween.to(icon, UIAnimationType.POSITION_Y, 800f).target(-80))
                .push(Tween.to(joinButton, UIAnimationType.POSITION_Y, 1000f).target(-50).delay(350f))
                .attachSequence()
                    .push(Tween.to(radioButton, UIAnimationType.POSITION_Y, 800f).target(-25).delay(1100f))
                    .push(Tween.to(webButton, UIAnimationType.POSITION_Y, 800f).target(-25))
                    .push(Tween.to(settingsButton, UIAnimationType.POSITION_Y, 800f).target(-25))
                .end()
                .build();

        if (this.showAnimation) animator.start();

        this.addComponents(joinButton.centerX().endY(), webButton.centerX().endY(), radioButton.centerX().endY(), settingsButton.centerX().endY(),
                modCopyright.centerX().endY(), mcCopyright.centerX().endY(), closeButton.endX(), icon.centerX().endY());
    }

    @Override
    public void tick() {
        this.animator.update();
        super.tick();
    }

    @Override
    protected void renderContainerBackground(MatrixStack matrixStack, double x, double y, double width, double height) {
        UIUtils.renderTexturedRect(BACKGROUND, x, y, width, height);

        float elapsedTime = this.showAnimation ? (System.currentTimeMillis() - this.firstRenderTime) / 2500F : 1F;
        float fadeInAlpha = this.showAnimation ? MathHelper.clamp(elapsedTime - 1F, 0F, 1F) : 1F;

        if (fadeInAlpha == 1F) this.showAnimation = false;

        this.closeButton.setCustomAlpha(fadeInAlpha);
        this.components.stream().filter(uiComponent -> uiComponent instanceof TextComponent).forEach(uiComponent -> {
            uiComponent.setCustomAlpha(fadeInAlpha);
        });
    }

    @Override
    public void onClose() {
        this.animator.clear();
        super.onClose();
    }

    @Override
    public double getScaleFactor() {
        return 4.5;
    }
}
