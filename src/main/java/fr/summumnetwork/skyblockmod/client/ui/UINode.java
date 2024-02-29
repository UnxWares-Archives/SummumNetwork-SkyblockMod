package fr.summumnetwork.skyblockmod.client.ui;

import net.minecraft.client.Minecraft;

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

public class UINode {

    protected double renderX, renderY, x, y, width, height;
    protected double scaleFactor;
    protected boolean centerX;
    protected boolean centerY;
    protected boolean endX;
    protected boolean endY;
    protected boolean isFullScreen;

    public UINode(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.renderX = this.x;
        this.renderY = this.y;
        this.width = width;
        this.height = height;
    }

    public UINode(double x, double y, double width, double height, double scaleFactor) {
        this.x = x;
        this.y = y;
        this.renderX = this.x;
        this.renderY = this.y;
        this.width = width / scaleFactor;
        this.height = height / scaleFactor;
        this.scaleFactor = scaleFactor;
    }

    public UINode(double width, double height) {
        this.width = width;
        this.height = height;
        this.x = this.getCenteredX();
        this.y = this.getCenteredY();
        this.renderX = this.x;
        this.renderY = this.y;
        this.centerX = true;
        this.centerY = true;
    }

    public UINode(double width, double height, double scaleFactor) {
        this.width = width / scaleFactor;
        this.height = height / scaleFactor;
        this.x = this.getCenteredX();
        this.y = this.getCenteredY();
        this.renderX = this.x;
        this.renderY = this.y;
        this.scaleFactor = scaleFactor;
        this.centerX = true;
        this.centerY = true;
    }

    public UINode(double scaleFactor) {
        this.width = (double) this.getScaledWidth() / scaleFactor;
        this.height = (double) this.getScaledHeight() / scaleFactor;
        this.renderX = this.x;
        this.renderY = this.y;
        this.scaleFactor = scaleFactor;
        this.isFullScreen = true;
    }

    public void updateNode() {
        if (this.centerX) this.setX(this.getCenteredX());
        if (this.centerY) this.setY(this.getCenteredY());
        if (this.endX) this.setX(this.getEndX());
        if (this.endY) this.setY(this.getEndY());
        if (this.isFullScreen) {
            this.width = this.getScaledWidth();
            this.height = this.getScaledHeight();
        }
        this.setRenderX(this.getX());
        this.setRenderY(this.getY());
    }

    public void updateNode(UINode parent) {
        if (this.centerX) this.setRenderX(this.getCenteredX(parent));
        if (this.centerY) this.setRenderY(this.getCenteredY(parent));
        if (this.endX) this.setRenderX(this.getEndX(parent));
        if (this.endY) this.setRenderY(this.getEndY(parent));
    }

    public boolean isMouseOver(double x, double y, double mouseX, double mouseY) {
        return mouseX >= x + this.renderX && mouseX <= x + this.renderX + this.width
                && mouseY >= y + this.renderY && mouseY <= y + this.renderY + this.height;
    }

    public double getCenteredX() {
        return (this.getScaledWidth() - this.getWidth()) / 2;
    }

    public double getCenteredY() {
        return (this.getScaledHeight() - this.getHeight()) / 2;
    }

    public double getCenteredX(UINode node) {
        return this.getX() + ((node.getWidth() - this.getWidth()) / 2);
    }

    public double getCenteredY(UINode node) {
        return this.getY() + ((node.getHeight() - this.getHeight())  / 2);
    }

    public double getEndX() {
        return this.getScaledWidth() - this.getWidth();
    }

    public double getEndY() {
        return this.getScaledHeight() - this.getHeight();
    }

    public double getEndX(UINode node) {
        return this.getX() + (node.getWidth() - this.getWidth());
    }

    public double getEndY(UINode node) {
        return this.getY() + (node.getHeight() - this.getHeight());
    }

    public int getScaledWidth() {
        return Minecraft.getInstance().getMainWindow().getScaledWidth();
    }

    public int getScaledHeight() {
        return Minecraft.getInstance().getMainWindow().getScaledHeight();
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getRenderX() {
        return renderX;
    }

    public double getRenderY() {
        return renderY;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setRenderX(double renderX) {
        this.renderX = renderX;
    }

    public void setRenderY(double renderY) {
        this.renderY = renderY;
    }

    public void setCenterX(boolean centerX) {
        this.centerX = centerX;
    }

    public void setCenterY(boolean centerY) {
        this.centerY = centerY;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getScaleFactor() {
        return scaleFactor;
    }
}
