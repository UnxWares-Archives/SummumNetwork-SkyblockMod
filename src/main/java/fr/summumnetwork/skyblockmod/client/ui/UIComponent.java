package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TooltipComponent;
import org.apache.logging.log4j.util.TriConsumer;

import java.util.Arrays;
import java.util.List;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public abstract class UIComponent extends UINode {

    public final FontManager fontManager;

    protected final List<UIComponent> children;
    protected final UINode parentNode;
    protected final List<TriConsumer<Double, Double, Integer>> mouseClickListeners;

    protected float customAlpha;

    public UIComponent(UINode parentNode, double x, double y, double width, double height) {
        super(x, y, width, height);
        this.fontManager = SkyblockMod.getClientManager().getFontManager();
        this.children = Lists.newArrayList();
        this.parentNode = parentNode;
        this.scaleFactor = parentNode.getScaleFactor();
        this.x = x / this.scaleFactor;
        this.y = y / this.scaleFactor;
        this.renderX = this.x;
        this.renderY = this.y;
        this.width = width / this.scaleFactor;
        this.height = height / this.scaleFactor;
        this.mouseClickListeners = Lists.newArrayList();
        this.customAlpha = -1;
    }

    public UIComponent(UINode parentNode, double x, double y, double width, double height, int customScaleFactor) {
        super(x, y, width, height);
        this.fontManager = SkyblockMod.getClientManager().getFontManager();
        this.children = Lists.newArrayList();
        this.parentNode = parentNode;
        this.scaleFactor = parentNode.getScaleFactor();
        this.x = x / customScaleFactor;
        this.y = y / customScaleFactor;
        this.renderX = this.x;
        this.renderY = this.y;
        this.width = width / customScaleFactor;
        this.height = height / customScaleFactor;
        this.mouseClickListeners = Lists.newArrayList();
        this.customAlpha = -1;
    }

    protected void init() {
        this.initComponent();

        for (UIComponent component : this.children) {
            component.init();
        }
    }

    protected abstract void initComponent();

    protected void render(MatrixStack matrixStack, double x, double y, int mouseX, int mouseY, float partialTicks) {
        this.renderComponent(matrixStack,
                x + this.renderX,
                y + this.renderY,
                this.width, this.height,
                mouseX, mouseY, partialTicks, this.getCustomAlpha() != -1f ? this.getCustomAlpha() : 1f);

        for (UIComponent component : this.children) {
            component.render(matrixStack, x + this.renderX, y + this.renderY, mouseX, mouseY, partialTicks);
        }

        this.children.stream().filter(c -> c instanceof TooltipComponent && this.isMouseOver(x, y, mouseX, mouseY))
                .forEach(t -> ((TooltipComponent) t).renderTooltip(matrixStack, mouseX, mouseY));
    }

    protected abstract void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha);

    @Override
    public void updateNode(UINode parent) {
        super.updateNode(parent);

        for (UIComponent component : this.children) {
            component.updateNode(this);
        }
    }

    public void tick() {
        for (UIComponent component : this.children) {
            component.tick();
        }
    }

    public void addChildren(UIComponent... components) {
        this.children.addAll(Arrays.asList(components));
    }

    @SafeVarargs
    public final void addMouseClickListeners(TriConsumer<Double, Double, Integer>... listeners) {
        this.mouseClickListeners.addAll(Arrays.asList(listeners));
    }

    protected void mouseClicked(double x, double y, double mouseX, double mouseY, int button) {
        this.mouseClickedComponent(mouseX, mouseY, button);

        for (UIComponent component : this.children) {
            if (!component.isMouseOver(x + this.renderX, y + this.renderY, mouseX, mouseY)) continue;
            component.mouseClicked(x + this.renderX, y + this.renderY, mouseX, mouseY, button);
        }
    }

    public void mouseClickedComponent(double mouseX, double mouseY, int button) {
        for (TriConsumer<Double, Double, Integer> listeners : this.mouseClickListeners) {
            listeners.accept(mouseX, mouseY, button);
        }
    }

    protected void keyPressed(int keyCode, int scanCode, int modifiers) {
        this.keyPressedComponent(keyCode, scanCode, modifiers);

        for (UIComponent component : this.children) {
            component.keyPressed(keyCode, scanCode, modifiers);
        }
    }

    public void keyPressedComponent(int keyCode, int scanCode, int modifiers) {

    }

    public UIComponent centerX() {
        this.renderX = this.getCenteredX(this.parentNode);
        this.centerX = true;
        return this;
    }

    public UIComponent centerY() {
        this.renderY = this.getCenteredY(this.parentNode);
        this.centerY = true;
        return this;
    }

    public UIComponent endX() {
        this.renderX = this.getEndX(this.parentNode);
        this.endX = true;
        return this;
    }

    public UIComponent endY() {
        this.renderY = this.getEndY(this.parentNode);
        this.endY = true;
        return this;
    }

    public float getCustomAlpha() {
        return customAlpha;
    }

    public void setCustomAlpha(float customAlpha) {
        this.customAlpha = customAlpha;
    }
}