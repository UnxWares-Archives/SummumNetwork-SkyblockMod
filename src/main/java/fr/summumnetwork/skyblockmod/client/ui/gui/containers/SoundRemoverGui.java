package fr.summumnetwork.skyblockmod.client.ui.gui.containers;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;

public class SoundRemoverGui extends UIContainer {

    private final UITexture texture;
    private final UITexture exitTexture;

    public SoundRemoverGui(){
        super(new TranslationTextComponent("gui.skyblockmod.soundremover.main"),
                1528,
                803);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/containers/sound_remover/main.png"), 1514, 789);
        this.exitTexture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/icons/close_button.png"), 58, 59);
    }

    @Override
    protected void initContainer() {
        final TexturedButtonComponent exitButton = new TexturedButtonComponent(this.getNode(), -30, 28, 58, 59, this.exitTexture, 0, 0, 58, 59);
        exitButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            this.closeScreen();
        });
        this.addComponents(exitButton.endX());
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
        return 3.5;
    }
}
