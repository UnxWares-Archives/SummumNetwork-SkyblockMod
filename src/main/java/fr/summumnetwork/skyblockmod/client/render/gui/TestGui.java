package fr.summumnetwork.skyblockmod.client.render.gui;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.render.button.ButtonTest;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;

public class TestGui extends Screen {

    private final ResourceLocation GUI_TEXTURE_LOCATION = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/test.png");

    private int xSize = 256;
    private int ySize = 205;

    private int guiLeft;
    private int guiTop;

    public TestGui() {
        super(new StringTextComponent("Custom GUI"));
    }

    protected void init() {
        this.guiLeft = (this.width - this.xSize) / 2;
        this.guiTop = (this.height - this.ySize) / 2;

        this.addButton(new ButtonTest(guiLeft + 44, guiTop + 72));

    }

    public void render(MatrixStack p_230430_1_, int p_230430_2_, int p_230430_3_, float p_230430_4_) {
        drawBackground(p_230430_1_);
        super.render(p_230430_1_, p_230430_2_, p_230430_3_, p_230430_4_);
    }

    private void drawBackground(MatrixStack p_230430_1_) {
        this.minecraft.getTextureManager().bind(GUI_TEXTURE_LOCATION);
        this.blit(p_230430_1_, guiLeft, guiTop, 0, 0, this.xSize, this.ySize);
    }
}
