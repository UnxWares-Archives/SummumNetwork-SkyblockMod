package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.client.Minecraft;

public class UINode {

    protected double renderX, renderY, x, y, width, height;
    protected int scaleFactor;

    public UINode(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.renderX = this.x;
        this.renderY = this.y;
        this.width = width;
        this.height = height;
    }

    public UINode(double x, double y, double width, double height, int scaleFactor) {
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
    }

    public UINode(double width, double height, int scaleFactor) {
        this.width = width / scaleFactor;
        this.height = height / scaleFactor;
        this.x = this.getCenteredX();
        this.y = this.getCenteredY();
        this.renderX = this.x;
        this.renderY = this.y;
        this.scaleFactor = scaleFactor;
    }

    public void update(boolean isCentered) {
        if (!isCentered) return;
        this.setX(this.getCenteredX());
        this.setY(this.getCenteredY());
        this.setRenderX(this.getX());
        this.setRenderY(this.getY());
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
        return Minecraft.getInstance().getWindow().getGuiScaledWidth();
    }

    public int getScaledHeight() {
        return Minecraft.getInstance().getWindow().getGuiScaledHeight();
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

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public int getScaleFactor() {
        return scaleFactor;
    }
}
