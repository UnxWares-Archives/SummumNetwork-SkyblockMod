package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.client.Minecraft;

public class UINode {

    protected int x, y, width, height;

    public UINode(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public UINode(int width, int height) {
        this.width = width;
        this.height = height;
        this.x = this.getCenteredX();
        this.y = this.getCenteredY();
    }

    public void update(boolean isCentered) {
        if (!isCentered) return;
        this.setX(this.getCenteredX());
        this.setY(this.getCenteredY());
    }

    public int getCenteredX() {
        return (this.getScaledWidth() - this.getWidth()) / 2;
    }

    public int getCenteredY() {
        return (this.getScaledHeight() - this.getHeight())  / 2;
    }

    public int getCenteredX(UINode node) {
        return this.getX() + ((node.getWidth() - this.getWidth()) / 2);
    }

    public int getCenteredY(UINode node) {
        return this.getY() + ((node.getHeight() - this.getHeight())  / 2);
    }

    public int getEndX() {
        return this.getScaledWidth() - this.getWidth();
    }

    public int getEndY() {
        return this.getScaledHeight() - this.getHeight();
    }

    public int getEndX(UINode node) {
        return this.getX() + (node.getWidth() - this.getWidth());
    }

    public int getEndY(UINode node) {
        return this.getY() + (node.getHeight() - this.getHeight());
    }

    public int getScaledWidth() {
        return Minecraft.getInstance().getWindow().getGuiScaledWidth();
    }

    public int getScaledHeight() {
        return Minecraft.getInstance().getWindow().getGuiScaledHeight();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }
}
