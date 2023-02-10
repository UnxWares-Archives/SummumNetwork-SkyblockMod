package fr.summumnetwork.skyblockmod.client.render.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;

public class TectScreen extends Screen {

    private static ResourceLocation BACKGROUND = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/rickroll.png");

    public TectScreen() {
        super(new StringTextComponent("tect"));
    }

    @Override
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks) {
        this.minecraft.getTextureManager().bind(BACKGROUND);
        blit(pMatrixStack, 0, 0, 0, 0, this.width, this.height);

        super.render(pMatrixStack, pMouseX, pMouseY, pPartialTicks);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
