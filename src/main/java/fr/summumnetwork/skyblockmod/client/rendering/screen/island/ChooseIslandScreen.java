package fr.summumnetwork.skyblockmod.client.rendering.screen.island;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.rendering.button.ButtonHover;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.play.client.CChatMessagePacket;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class ChooseIslandScreen extends Screen {

    private final ResourceLocation GUI_TEXTURE_LOCATION = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/island/chooseisland.png");

    private int xSize = 256;
    private int ySize = 205;

    private int guiLeft;
    private int guiTop;

    public ChooseIslandScreen() {
        super(new StringTextComponent("Choose Island"));
    }

    protected void init() {
        this.guiLeft = (this.width - this.xSize) / 2;
        this.guiTop = (this.height - this.ySize) / 2;

        this.addButton(new ButtonHover(guiLeft + 44, guiTop + 72, (button) -> {
            PlayerEntity player = Minecraft.getInstance().player;

            player.closeContainer();

            Minecraft.getInstance().getConnection().send(new CChatMessagePacket("/is create default"));
        }));
        this.addButton(new ButtonHover(guiLeft + 169, guiTop + 72, (button) -> {
            PlayerEntity player = Minecraft.getInstance().player;

            player.closeContainer();

            Minecraft.getInstance().getConnection().send(new CChatMessagePacket("/is create big"));
        }));
        this.addButton(new ButtonHover(guiLeft + 107, guiTop + 109, (button) -> {
            PlayerEntity player = Minecraft.getInstance().player;

            player.closeContainer();

            Minecraft.getInstance().getConnection().send(new CChatMessagePacket("/is create desert"));
        }));
        this.addButton(new ButtonHover(guiLeft + 44, guiTop + 142, (button) -> {
            PlayerEntity player = Minecraft.getInstance().player;

            player.closeContainer();

            Minecraft.getInstance().getConnection().send(new CChatMessagePacket("/is create null"));
        }));
        this.addButton(new ButtonHover(guiLeft + 169, guiTop + 142, (button) -> {
            PlayerEntity player = Minecraft.getInstance().player;

            player.closeContainer();

            Minecraft.getInstance().getConnection().send(new CChatMessagePacket("/is create null"));
        }));

    }

    public void render(MatrixStack p_230430_1_, int p_230430_2_, int p_230430_3_, float p_230430_4_) {
        drawBackground(p_230430_1_);
        super.render(p_230430_1_, p_230430_2_, p_230430_3_, p_230430_4_);
    }

    private void drawBackground(MatrixStack p_230430_1_) {
        this.minecraft.getTextureManager().bind(GUI_TEXTURE_LOCATION);
        this.blit(p_230430_1_, guiLeft, guiTop, 0, 0, this.xSize, this.ySize);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
