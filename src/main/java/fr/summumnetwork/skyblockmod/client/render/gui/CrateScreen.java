package fr.summumnetwork.skyblockmod.client.render.gui;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.containers.CrateContainer;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;

import java.util.ArrayList;

public class CrateScreen extends ContainerScreen<CrateContainer> {

    private final ResourceLocation GUI_TEXTURE_LOCATION = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/crate.png");
    private final ArrayList<ItemStack> loots = Lists.newArrayList();

    private int xSize = 256;
    private int ySize = 138;

    private int guiLeft;
    private int guiTop;

    public CrateScreen(CrateContainer container, PlayerInventory playerInventory, ITextComponent title) {
        super(container, playerInventory, title);
        CrateTile tile = (CrateTile) container.getTile();
        SkyblockMod.LOGGER.info(container.getLoots());

        /*container.getTile().getLoots().forEach((item, json) -> {
            ItemStack stack = container.getTile().getItemFromJSON(item, json);

            SkyblockMod.LOGGER.info(item);

            loots.add(stack);
        });*/
    }

    protected void init() {
        this.guiLeft = (this.width - this.xSize) / 2;
        this.guiTop = (this.height - this.ySize) / 2;
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialsTicks) {
        this.renderBackground(matrixStack);
        super.render(matrixStack, mouseX, mouseY, partialsTicks);

        for (ItemStack it : loots) {
            SkyblockMod.LOGGER.info("Loop: " + it);
        }
    }

    @Override
    protected void renderBg(MatrixStack p_230450_1_, float p_230450_2_, int p_230450_3_, int p_230450_4_) {
        this.minecraft.getTextureManager().bind(GUI_TEXTURE_LOCATION);
        this.blit(p_230450_1_, guiLeft, guiTop, 0, 0, this.xSize, this.ySize);
    }

    @Override
    protected void renderLabels(MatrixStack p_230451_1_, int p_230451_2_, int p_230451_3_) {

    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
