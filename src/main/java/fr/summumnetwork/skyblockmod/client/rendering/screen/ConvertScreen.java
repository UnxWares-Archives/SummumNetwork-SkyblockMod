package fr.summumnetwork.skyblockmod.client.rendering.screen;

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

        this.imageWidth = 256;
        this.imageHeight = 214;
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(matrixStack);
        ConvertContainer.ConvertSlot convertSlot = this.menu.getConvertSlot();

        this.menu.slots.remove(convertSlot);
        super.render(matrixStack, mouseX, mouseY, partialTicks);
        this.menu.slots.add(convertSlot);

        if (this.isHovering(convertSlot.x, convertSlot.y, convertSlot.getWidth(), convertSlot.getHeight(), mouseX, mouseY) && convertSlot.isActive()) {
            this.hoveredSlot = convertSlot;
            RenderSystem.disableDepthTest();
            RenderSystem.colorMask(true, true, true, false);

            int slotColor = this.getSlotColor(convertSlot.x);
            this.fillGradient(matrixStack, this.leftPos + convertSlot.x, this.topPos + convertSlot.y, this.leftPos + convertSlot.x + convertSlot.getWidth(), this.topPos + convertSlot.y + convertSlot.getHeight(), slotColor, slotColor);
            RenderSystem.colorMask(true, true, true, true);
            RenderSystem.enableDepthTest();
        }

        this.renderTooltip(matrixStack, mouseX, mouseY);
    }

    public boolean isHovering(Slot slot, double mouseX, double mouseY) {
        return slot instanceof ConvertContainer.ConvertSlot || this.isHovering(slot.x, slot.y, 16, 16, mouseX, mouseY);
    }


    public boolean isHovering(int x, int y, int width, int height, double mouseX, double mouseY) {
        return mouseX >= this.leftPos + x - 1 && mouseX <= this.leftPos + x + width + 1 && mouseY >= this.topPos + y - 1 && mouseY <= this.topPos + y + height + 1;
    }

    @Override
    protected void renderLabels(MatrixStack p_230451_1_, int p_230451_2_, int p_230451_3_) {

    }

    @Override
    protected void renderBg(MatrixStack matrixStack, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.minecraft.getTextureManager().bind(BACKGROUND);
        this.blit(matrixStack, (this.width - this.imageWidth) / 2, (this.height - this.imageHeight) / 2, 0, 0, this.imageWidth, this.imageHeight);
    }
}
