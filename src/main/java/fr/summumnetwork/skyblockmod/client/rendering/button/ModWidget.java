package fr.summumnetwork.skyblockmod.client.rendering.button;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class ModWidget extends Widget {

    private ResourceLocation widgetTexture;

    private int textureXDrawPoint;
    private int textureYDrawPoint;
    private int textureXDrawPointOnHover;
    private int textureYDrawPointOnHover;

    public ModWidget(int XDrawPoint, int YDrawPoint, int ButtonXSize, int ButtonYSize, int textureXDrawPoint, int textureYDrawPoint, int textureXDrawPointOnHover, int textureYDrawPointOnHover, ResourceLocation widgetTexture, ITextComponent textComponent) {
        super(XDrawPoint, YDrawPoint, ButtonXSize, ButtonYSize, textComponent);
        this.textureXDrawPoint = textureXDrawPoint;
        this.textureYDrawPoint = textureYDrawPoint;
        this.textureXDrawPointOnHover = textureXDrawPointOnHover;
        this.textureYDrawPointOnHover = textureYDrawPointOnHover;
        this.widgetTexture = widgetTexture;
    }

    @Override
    public void renderButton(MatrixStack p_230431_1_, int p_230431_2_, int p_230431_3_, float p_230431_4_) {
        Minecraft minecraft = Minecraft.getInstance();
        FontRenderer fontrenderer = minecraft.font;
        minecraft.getTextureManager().bind(widgetTexture);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, this.alpha);
        int i = this.getYImage(this.isHovered());
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        this.blit(p_230431_1_, this.x, this.y, textureXDrawPoint, textureYDrawPoint, this.width, this.height);
        /*If button is hover by player*/
        if (this.isHovered) this.blit(p_230431_1_, this.x, this.y, textureXDrawPointOnHover, textureYDrawPointOnHover, this.width, this.height);

        this.renderBg(p_230431_1_, minecraft, p_230431_2_, p_230431_3_);
        int j = getFGColor();
        drawCenteredString(p_230431_1_, fontrenderer, this.getMessage(), this.x + this.width / 2, this.y + (this.height - 8) / 2, j | MathHelper.ceil(this.alpha * 255.0F) << 24);
    }
}
