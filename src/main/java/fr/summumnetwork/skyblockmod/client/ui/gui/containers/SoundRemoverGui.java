package fr.summumnetwork.skyblockmod.client.ui.gui.containers;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.blocks.sound_remover.SoundRemoverManager;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.Sound;
import net.minecraft.client.audio.SoundEngine;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;

import java.util.List;

public class SoundRemoverGui extends UIContainer {

    private final UITexture texture;
    private final UITexture exitTexture;
    private final UITexture tierTexture;
    private final SoundRemoverType soundRemoverType;
    private final SoundRemoverManager soundRemoverManager;

    public SoundRemoverGui(SoundRemoverType soundRemoverType, SoundRemoverManager soundRemoverManager){
        super(new TranslationTextComponent("gui.skyblockmod.soundremover.main"),
                1528,
                803);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/containers/sound_remover/main.png"), 1514, 789);
        this.exitTexture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/icons/close_button.png"), 58, 59);
        this.tierTexture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/sound_remover/sound_remover_components.png"), 1024, 256);
        this.soundRemoverType = soundRemoverType;
        this.soundRemoverManager = soundRemoverManager;
    }

    @Override
    protected void initContainer() {
        final TexturedButtonComponent exitButton = new TexturedButtonComponent(this.getNode(), -30, 28, 58, 59, this.exitTexture, 0, 0, 58, 59);
        final TextComponent warningText = new TextComponent(this.getNode(), 0, -5, new TranslationTextComponent("gui.skyblockmod.sound_remover.warning").getString(), 0.06f, ColorUtils.WHITE.getColor());

        final TexturedButtonComponent tierBackground = new TexturedButtonComponent(this.getNode(), -158, 226, 138, 49, this.tierTexture, 639, 139, 138, 49);
        final TextComponent tierText = new TextComponent(this.getNode(), 0, 0, new TranslationTextComponent("gui.skyblockmod.sound_remover.tier", this.soundRemoverType.getId()).getString(), 0.06f, ColorUtils.WHITE.getColor());
        final TexturedButtonComponent tierButton = new TexturedButtonComponent(this.getNode(), -159, 314, 128, 135, this.tierTexture, 2, 2, 128, 135);


        exitButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.closeScreen();
        });

        tierBackground.addChildren(tierText.centerX().centerY());
        this.addComponents(exitButton.endX(), warningText.centerX().endY(), tierBackground.endX(), tierButton.endX());

        soundRemoverManager.getAssignedName();
    }

    @Override
    public void onClose() {
        super.onClose();
    }

    @Override
    protected void renderContainerBackground(MatrixStack matrixStack, double x, double y, double width, double height) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height);
    }

    @Override
    public double getScaleFactor() {
        return 3.2;
    }
}
