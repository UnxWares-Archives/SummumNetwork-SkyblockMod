package fr.summumnetwork.skyblockmod.client.ui;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.util.ResourceLocation;

public class UITexture {

    private final ResourceLocation texture;
    private final double width;
    private final double height;

    public UITexture(ResourceLocation texture, double width, double height) {
        this.texture = texture;
        this.width = width;
        this.height = height;
    }

    public ResourceLocation getTexture() {
        return texture;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
