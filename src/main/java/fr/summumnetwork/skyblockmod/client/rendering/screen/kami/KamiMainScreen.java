package fr.summumnetwork.skyblockmod.client.rendering.screen.kami;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.KamiModule;
import fr.summumnetwork.skyblockmod.client.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.client.rendering.RenderUtils;
import fr.summumnetwork.skyblockmod.client.rendering.button.TexturedButton;
import net.minecraft.client.gui.IngameGui;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.AttackIndicatorStatus;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import org.lwjgl.opengl.GL11;

import java.util.Objects;

public class KamiMainScreen extends Screen {

    private final KamiModulesManager modulesManager = SkyblockMod.getClientManager().getKamiModulesManager();

    private final TexturedButton modulesMenuButton = new TexturedButton(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/kami/kami_main.png"),
            0, 0, 55, 13, 0f, 0.85f, 0.6f, 1f, (button) -> System.out.println("Button Pressed"));

    private KamiModule selectedModule;
    private int scaledWidth;
    private int scaledHeight;
    private int entryAnimationTick;

    public KamiMainScreen() {
        super(new TranslationTextComponent("screen.summumskyblockmod.kami-main"));
    }

    @Override
    protected void init() {
        this.scaledWidth = this.minecraft.getWindow().getGuiScaledWidth();
        this.scaledHeight = this.minecraft.getWindow().getGuiScaledHeight();

        this.entryAnimationTick = 0;
    }

    @Override
    public void render(MatrixStack pMatrixStack, int pMouseX, int pMouseY, float pPartialTicks) {
        super.render(pMatrixStack, pMouseX, pMouseY, pPartialTicks);
        modulesManager.getRegisteredModules().forEach((id, module) -> module.displayModuleBorder());
        this.renderMiddleElements(pMatrixStack, pMouseX, pMouseY, pPartialTicks);
    }

    private void renderMiddleElements(MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        int imageWidth = 110;
        int imageHeight = 85;
        int xPoint = this.scaledWidth / 2 - imageWidth / 2;
        int yPoint = this.scaledHeight / 2 - imageHeight / 2 - this.entryAnimationTick;

        RenderUtils.renderTexturedRect(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/kami/kami_main.png"),
                xPoint, yPoint, imageWidth, imageHeight, 0f, 0f, 1f, 0.85f);

        this.modulesMenuButton.updateBounds(xPoint + (imageWidth / 2) - (48 / 2), yPoint + imageHeight - 8);

        this.modulesMenuButton.render(matrixStack, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean mouseClicked(double pMouseX, double pMouseY, int pButton) {
        for (KamiModule module : modulesManager.getRegisteredModules().values()) {
            if (isMouseInModule(module, pMouseX, pMouseY)) {
                this.selectedModule = module;
                return true;
            }
        }

        if (this.modulesMenuButton.isMouseOver(pMouseX, pMouseY)) this.modulesMenuButton.onPress();

        return super.mouseClicked(pMouseX, pMouseY, pButton);
    }

    @Override
    public boolean mouseReleased(double pMouseX, double pMouseY, int pButton) {
        if (this.selectedModule != null) {
            modulesManager.saveModule(this.selectedModule.getId());
            this.selectedModule = null;
            return true;
        }
        return super.mouseReleased(pMouseX, pMouseY, pButton);
    }

    @Override
    public boolean mouseDragged(double pMouseX, double pMouseY, int pButton, double pDragX, double pDragY) {
        if (selectedModule != null) {
            int newX = this.selectedModule.x + (int) pDragX;
            int newY = this.selectedModule.y + (int) pDragY;

            if (newX < 0) newX = 0;
            else if (newX + this.selectedModule.width > this.scaledWidth) newX = this.scaledWidth - this.selectedModule.width;

            if (newY < 0) newY = 0;
            else if (newY + this.selectedModule.height > this.scaledHeight) newY = this.scaledHeight - this.selectedModule.height;

            this.selectedModule.x = newX;
            this.selectedModule.y = newY;
            return true;
        }
        return super.mouseDragged(pMouseX, pMouseY, pButton, pDragX, pDragY);
    }

    @Override
    public void tick() {
        super.tick();
        if (!(this.entryAnimationTick >= 20)) this.entryAnimationTick += 5;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void onClose() {
        super.onClose();
        this.modulesManager.enableCrosshairs();
        for (KamiModule module : modulesManager.getRegisteredModules().values())
            modulesManager.saveModule(module.getId());
    }

    private boolean isMouseInModule(KamiModule module, double mouseX, double mouseY) {
        return mouseX >= module.x && mouseX <= module.x + module.width
                && mouseY >= module.y && mouseY <= module.y + module.height;
    }
}
