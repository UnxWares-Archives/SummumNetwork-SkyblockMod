package fr.summumnetwork.skyblockmod.client.ui.containers;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import fr.summumnetwork.skyblockmod.client.ui.components.TestUIComponent;
import fr.summumnetwork.skyblockmod.client.ui.components.WhiteUIComponent;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldVertexBufferUploader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.text.TranslationTextComponent;
import org.lwjgl.opengl.GL11;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class TestUiContainer extends UIContainer {

    public TestUiContainer() {
        super(new TranslationTextComponent("screen.skyblockmod.test"),
                1512 / 4,
                787 / 4);
    }

    @Override
    protected void initContainer() {
        UIComponent component = new TestUIComponent(this.getNode(), 0, 0, 80, 80).centerX().centerY();
        UIComponent component1 = new WhiteUIComponent(component, 0, 0, 20, 20).centerY();

        UIComponent component2 = new TestUIComponent(this.getNode(), 10, 0, 80, 80).centerY();
        UIComponent component3 = new WhiteUIComponent(component2, 0, 0, 20, 20).centerX().centerY();

        UIComponent component4 = new TestUIComponent(this.getNode(), -10, 0, 80, 80).endX().centerY();
        UIComponent component5 = new WhiteUIComponent(component4, 0, 0, 20, 20).endX().centerY();

        component.addChildren(component1);
        component2.addChildren(component3);
        component4.addChildren(component5);
        this.addComponents(component, component2, component4);
    }

    @Override
    protected void renderContainerBackground(MatrixStack matrixStack, int x, int y, int width, int height) {
        matrixStack.popPose();

        RenderSystem.enableBlend();
        RenderSystem.disableTexture();
        RenderSystem.defaultBlendFunc();

        final Tessellator tessellator = Tessellator.getInstance();
        final BufferBuilder builder = tessellator.getBuilder();

        builder.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_COLOR);
        builder.vertex(x, y, 0).color(255, 255, 255, 255).endVertex();
        builder.vertex(x, y + height, 0).color(255, 255, 255, 255).endVertex();
        builder.vertex(x + width, y + height, 0).color(255, 255, 255, 255).endVertex();
        builder.vertex(x + width, y, 0).color(255, 255, 255, 255).endVertex();

        builder.end();
        WorldVertexBufferUploader.end(builder);

        RenderSystem.enableTexture();
        RenderSystem.disableBlend();

        matrixStack.pushPose();
    }
}
