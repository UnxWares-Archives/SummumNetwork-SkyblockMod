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

public abstract class UIContainer extends Screen {

    protected final List<UIComponent> components;

    protected UINode node;
    protected boolean isCentered;

    /* Default Constructor */
    protected UIContainer(ITextComponent title, int x, int y, int width, int height) {
        super(title);
        this.components = Lists.newArrayList();
        this.node = new UINode(x, y, width, height);
        this.isCentered = false;
    }


    /* Centered Constructor */
    protected UIContainer(ITextComponent title, int width, int height) {
        super(title);
        this.components = Lists.newArrayList();
        this.node = new UINode(width, height);
        this.isCentered = true;
    }

    @Override
    protected void init() {
        super.init();

        for (UIComponent component : this.components) {
            component.init();
        }

        this.initContainer();
    }

    @Override
    public void render(@NotNull MatrixStack matrixStack, int mouseX, int mouseY, float partialTicks) {
        this.renderContainerBackground(matrixStack, this.getNode().getX(), this.getNode().getY(), this.getNode().getWidth(), this.getNode().getHeight());
        for (UIComponent component : this.components) {
            component.render(matrixStack, this.getNode().getX(), this.getNode().getY(), mouseX, mouseY, partialTicks);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (UIComponent component : components) {
            if (!component.isMouseOver(mouseX, mouseY)) continue;
            component.mouseClicked(mouseX, mouseY, button);
            return true;
        }
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    protected void addComponents(UIComponent ...components) {
        this.components.addAll(Arrays.asList(components));
    }

    protected abstract void initContainer();

    protected abstract void renderContainerBackground(MatrixStack matrixStack, int x, int y, int width, int height);

    public void update() {
        this.getNode().update(this.isCentered);

        for (UIComponent component : this.components) {
            component.update();
        }
    }

    public UINode getNode() {
        return node;
    }
}
