package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;

import java.util.Arrays;
import java.util.List;

public abstract class UIComponent extends UINode {

    protected final List<UIComponent> children;
    protected final UINode parentNode;

    public UIComponent(UINode parentNode, int x, int y, int width, int height) {
        super(x, y, width, height);
        this.children = Lists.newArrayList();
        this.parentNode = parentNode;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    protected void init() {
        this.initComponent();

        for (UIComponent component : this.children) {
            component.init();
        }
    }

    protected abstract void initComponent();

    protected void render(MatrixStack matrixStack, int x, int y, int mouseX, int mouseY, float partialTicks) {
        this.renderComponent(matrixStack,
                x + this.x,
                y + this.y,
                mouseX, mouseY, partialTicks);

        for (UIComponent component : this.children) {
            component.render(matrixStack, x + this.x, y + this.y, mouseX, mouseY, partialTicks);
        }
    }

    protected abstract void renderComponent(MatrixStack matrixStack, int x, int y, int mouseX, int mouseY, float partialTicks);

    protected void update() {

    }

    public void addChildren(UIComponent... components) {
        this.children.addAll(Arrays.asList(components));
    }

    public UIComponent centerX() {
        this.x = this.getCenteredX(this.parentNode);
        return this;
    }

    public UIComponent centerY() {
        this.y = this.getCenteredY(this.parentNode);
        return this;
    }

    public UIComponent endX() {
        this.x = this.getEndX(this.parentNode);
        return this;
    }

    protected UIComponent endY() {
        this.y = this.getEndY(this.parentNode);
        return this;
    }

    protected void mouseClicked(double mouseX, double mouseY, int button) {
        this.mouseClickedComponent(mouseX, mouseY, button);

        for (UIComponent component : this.children) {
            component.mouseClickedComponent(mouseX, mouseY, button);
        }
    }

    public abstract void mouseClickedComponent(double mouseX, double mouseY, int button);

    public boolean isMouseOver(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
}