package fr.summumnetwork.skyblockmod.client.rendering.screen.kami;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.KamiModule;
import fr.summumnetwork.skyblockmod.client.kami.KamiModulesManager;
import net.minecraft.client.gui.IngameGui;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.AttackIndicatorStatus;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;
import org.lwjgl.opengl.GL11;

public class KamiMainScreen extends Screen {

    private final KamiModulesManager modulesManager = SkyblockMod.getClientManager().getKamiModulesManager();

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
        this.renderMiddleElements(pMatrixStack);
        super.render(pMatrixStack, pMouseX, pMouseY, pPartialTicks);
        modulesManager.getRegisteredModules().forEach((id, module) -> module.displayModuleBorder());
    }

    private void renderMiddleElements(MatrixStack matrixStack) {
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferBuilder = tessellator.getBuilder();

        int imageWidth = 110;
        int imageHeight = 85;
        float xPoint = (float) this.scaledWidth / 2 - (float) imageWidth / 2;
        float yPoint = (float) this.scaledHeight / 2 - (float) imageHeight / 2 - this.entryAnimationTick;

        RenderSystem.enableBlend();
        RenderSystem.enableTexture();
        RenderSystem.defaultBlendFunc();
        this.minecraft.getTextureManager().bind(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/kami/kami_main.png"));

        bufferBuilder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);
        bufferBuilder.vertex(xPoint, yPoint + 0, 0).uv(0, 0).endVertex();
        bufferBuilder.vertex(xPoint, yPoint + imageHeight, 0).uv(0, 0.85f).endVertex();
        bufferBuilder.vertex(xPoint + imageWidth, yPoint + imageHeight, 0).uv(1, 0.85f).endVertex();
        bufferBuilder.vertex(xPoint + imageWidth, yPoint + 0, 0).uv(1, 0).endVertex();

        bufferBuilder.end();
        WorldVertexBufferUploader.end(bufferBuilder);

        RenderSystem.bindTexture(0);
        RenderSystem.disableBlend();
    }

    @Override
    public boolean mouseClicked(double pMouseX, double pMouseY, int pButton) {
        for (KamiModule module : modulesManager.getRegisteredModules().values()) {
            if (isMouseInModule(module, pMouseX, pMouseY)) {
                this.selectedModule = module;
                return true;
            }
        }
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
