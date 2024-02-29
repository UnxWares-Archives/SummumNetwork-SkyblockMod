package fr.summumnetwork.skyblockmod.client.ui.gui.components.misc;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import net.minecraft.client.gui.screen.Screen;
import org.lwjgl.glfw.GLFW;

import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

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

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class TextInputComponent extends UIComponent {

    private final StringBuilder textBuilder;
    private final float scale;
    private final Color color;
    private final int maxChars;
    private final double defaultWidth;
    private final double defaultHeight;
    private final List<Consumer<String>> textChangeListeners;

    private TextComponent textComponent;
    private boolean isFocused;
    private int animationTicks;
    private String defaultValue;

    public TextInputComponent(UINode parentNode, double x, double y, double width, double height, float scale, Color color, int maxChars) {
        super(parentNode,
                x,
                y,
                width,
                height,
                1);
        this.textBuilder = new StringBuilder();
        this.scale = scale;
        this.color = color;
        this.maxChars = maxChars;
        this.defaultWidth = width;
        this.defaultHeight = height;
        this.textChangeListeners = Lists.newArrayList();
    }

    public TextInputComponent(UINode parentNode, double x, double y, double width, double height, float scale, Color color, String defaultText, int maxChars) {
        super(parentNode,
                x,
                y,
                SkyblockMod.getClientManager().getFontManager().getTextWidth(defaultText) * scale,
                SkyblockMod.getClientManager().getFontManager().getTextHeight(defaultText) * scale,
                1);
        this.textBuilder = new StringBuilder(defaultText);
        this.scale = scale;
        this.color = color;
        this.maxChars = maxChars;
        this.defaultWidth = width;
        this.defaultHeight = height;
        this.textChangeListeners = Lists.newArrayList();
    }

    @Override
    protected void initComponent() {
        this.textComponent = new TextComponent(this, 0, 0, this.textBuilder.toString(), scale, this.color);
        if (this.textBuilder.length() > 0) this.updateText(this.textBuilder.toString());

        this.addChildren(this.textComponent.centerY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        if (this.isFocused && this.animationTicks % 30 > 15) UIUtils.renderColoredVerticalLine(x + width + 1, y + 1, 2.0f, height - 2, this.color);
    }

    @Override
    public void mouseClickedComponent(double mouseX, double mouseY, int button) {
        super.mouseClickedComponent(mouseX, mouseY, button);
        this.isFocused = true;
    }

    @Override
    public void keyPressedComponent(int keyCode, int scanCode, int modifiers) {
        super.keyPressedComponent(keyCode, scanCode, modifiers);
        if (!this.isFocused) return;

        final String keyString = GLFW.glfwGetKeyName(keyCode, keyCode);

        if (keyString == null) {
            switch (keyCode) {
                case GLFW.GLFW_KEY_SPACE:
                    this.textBuilder.append(" ");
                    break;
                case GLFW.GLFW_KEY_BACKSPACE:
                    if (this.textBuilder.length() >= 1)
                        this.textBuilder.deleteCharAt(this.textBuilder.length() - 1);
                    break;
                case GLFW.GLFW_KEY_ENTER:
                    if (this.textBuilder.toString().isEmpty()) this.textBuilder.append(this.defaultValue);
                    this.unFocus();
                default:
            }
        } else if (Screen.hasShiftDown()) {
            if (!(this.textBuilder.length() > this.maxChars)) this.textBuilder.append(keyString.toUpperCase());
        } else {
            if (!(this.textBuilder.length() > this.maxChars)) this.textBuilder.append(keyString);
        }
        this.updateText(this.textBuilder.toString());
    }

    @Override
    public void tick() {
        super.tick();
        this.animationTicks++;
    }

    private void unFocus() {
        this.isFocused = false;

        for (Consumer<String> textChangeListener : this.textChangeListeners) {
            textChangeListener.accept(this.textBuilder.toString());
        }
    }

    private void updateText(String text) {
        this.width = SkyblockMod.getClientManager().getFontManager().getTextWidth(text) * scale;
        this.height = SkyblockMod.getClientManager().getFontManager().getTextHeight(text) * scale;

        if (this.textBuilder.toString().isEmpty()) {
            this.width = this.defaultWidth;
            this.height = this.defaultHeight;
        }

        this.textComponent.setText(text);
    }

    @SafeVarargs
    public final void addTextChangeListener(Consumer<String>... textChangeListener) {
        this.textChangeListeners.addAll(Arrays.asList(textChangeListener));
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public void setValue(String value) {
        if (value.length() > this.maxChars) return;

        this.textBuilder.delete(0, this.textBuilder.length());
        this.textBuilder.append(value);
        this.updateText(value);
        this.unFocus();
    }

    public String getValue(){
        return this.textBuilder.toString();
    }
}
