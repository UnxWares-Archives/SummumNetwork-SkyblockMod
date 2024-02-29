package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class UIContainer extends Screen {

    protected final List<UIComponent> components;

    protected UINode node;
    protected long firstRenderTime;

    /* Default Constructor */
    public UIContainer(ITextComponent title, double x, double y, double width, double height) {
        super(title);
        this.components = Lists.newArrayList();
        this.node = new UINode(x, y, width, height, this.getScaleFactor());
        this.node.setCenterX(false);
        this.node.setCenterY(false);
    }


    /* Centered Constructor */
    public UIContainer(ITextComponent title, double width, double height) {
        super(title);
        this.components = Lists.newArrayList();
        this.node = new UINode(width, height, this.getScaleFactor());
        this.node.setCenterX(true);
        this.node.setCenterY(true);
    }

    /* Full screen Constructor */
    public UIContainer(ITextComponent title) {
        super(title);
        this.components = Lists.newArrayList();
        this.node = new UINode(this.getScaleFactor());
    }

    @Override
    protected void init() {
        super.init();
        this.components.clear();
        this.firstRenderTime = 0L;
        this.initContainer();

        for (UIComponent component : this.components) {
            component.init();
        }
    }

    @Override
    public void render(@NotNull MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        if (this.firstRenderTime == 0L) this.firstRenderTime = System.currentTimeMillis();

        this.renderContainerBackground(matrixStack, this.getNode().getX(), this.getNode().getY(), this.getNode().getWidth(), this.getNode().getHeight());
        for (UIComponent component : this.components) {
            component.render(matrixStack, this.getNode().getX(), this.getNode().getY(), mouseX, mouseY, partialTicks);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (UIComponent component : this.components) {
            if (!component.isMouseOver(this.getNode().getX(), this.getNode().getY(), mouseX, mouseY)) continue;
            component.mouseClicked(this.getNode().getX(), this.getNode().getY(), mouseX, mouseY, button);
        }
        return true;
    }

    @Override
    public void tick() {
        super.tick();
        this.getNode().updateNode();

        for (UIComponent component : this.components) {
            component.updateNode(this.getNode());
            component.tick();
        }
    }

    @Override
    public boolean keyPressed(int pKeyCode, int pScanCode, int pModifiers) {
        for (UIComponent component : this.components) {
            component.keyPressed(pKeyCode, pScanCode, pModifiers);
        }
        return super.keyPressed(pKeyCode, pScanCode, pModifiers);
    }

    protected void resetFirstRenderTime() {
        this.firstRenderTime = System.currentTimeMillis();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    protected void addComponents(UIComponent ...components) {
        this.components.addAll(Arrays.asList(components));
    }

    protected abstract void initContainer();

    protected abstract void renderContainerBackground(MatrixStack matrixStack, double x, double y, double width, double height);

    public UINode getNode() {
        return node;
    }

    public abstract double getScaleFactor();
}
