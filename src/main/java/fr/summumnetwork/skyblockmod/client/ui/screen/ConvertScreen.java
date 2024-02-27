package fr.summumnetwork.skyblockmod.client.ui.screen;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import net.minecraft.client.gui.screen.inventory.ContainerScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.Slot;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;

public class ConvertScreen extends ContainerScreen<ConvertContainer> {

    private static final ResourceLocation BACKGROUND = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/container/convert.png");

    public ConvertScreen(ConvertContainer container, PlayerInventory playerInventory, ITextComponent title) {
        super(container, playerInventory, title);

        this.width = 256;
        this.height = 214;
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        ConvertContainer.ConvertSlot convertSlot = this.container.getConvertSlot();

        this.container.inventorySlots.remove(convertSlot);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
        this.container.inventorySlots.add(convertSlot);

        /*if (this.isHovering(convertSlot.xPos, convertSlot.yPos, convertSlot.getWidth(), convertSlot.getHeight(), mouseX, mouseY) && convertSlot.isEnabled()) {
            this.hoveredSlot = convertSlot;
            RenderSystem.disableDepthTest();
            RenderSystem.colorMask(true, true, true, false);

            int slotColor = this.getSlotColor(convertSlot.xPos);
            this.fillGradient(matrixStack, this.guiLeft + convertSlot.xPos, this.guiTop + convertSlot.yPos, this.guiLeft + convertSlot.xPos + convertSlot.getWidth(), this.guiTop + convertSlot.yPos + convertSlot.getHeight(), slotColor, slotColor);
            RenderSystem.colorMask(true, true, true, true);
            RenderSystem.enableDepthTest();
        }*/

        this.renderHoveredTooltip(matrixStack, mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(MatrixStack p_230451_1_, int p_230451_2_, int p_230451_3_) {
        
    }

    @Override
    protected void renderHoveredTooltip(MatrixStack p_230459_1_, int p_230459_2_, int p_230459_3_) {
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(MatrixStack matrixStack, float v, int i, int i1) {
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.minecraft.getTextureManager().bindTexture(BACKGROUND);
        this.blit(matrixStack, (this.width - this.xSize) / 2, (this.height - this.ySize) / 2, 0, 0, this.xSize, this.ySize);
    }

    public boolean isHovering(Slot slot, double mouseX, double mouseY) {
        return slot instanceof ConvertContainer.ConvertSlot || this.isHovering(slot.xPos, slot.yPos, 16, 16, mouseX, mouseY);
    }


    public boolean isHovering(int x, int y, int width, int height, double mouseX, double mouseY) {
        return mouseX >= this.guiLeft + x - 1 && mouseX <= this.guiLeft + x + width + 1 && mouseY >= this.guiTop + y - 1 && mouseY <= this.guiTop + y + height + 1;
    }
}
