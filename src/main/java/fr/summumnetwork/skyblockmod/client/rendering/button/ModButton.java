package fr.summumnetwork.skyblockmod.client.rendering.button;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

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

public class ModButton extends ModWidget {

    protected final ModButton.IPressable onPress;

    public ModButton(int XDrawPoint, int YDrawPoint, int ButtonXSize, int ButtonYSize, int textureXDrawPoint, int textureYDrawPoint, int textureXDrawPointOnHover, int textureYDrawPointOnHover, ResourceLocation buttonTexture, ITextComponent textComponent, ModButton.IPressable p_i232256_6_) {
        super(XDrawPoint, YDrawPoint, ButtonXSize, ButtonYSize, textureXDrawPoint, textureYDrawPoint, textureXDrawPointOnHover, textureYDrawPointOnHover, buttonTexture, textComponent);
        this.onPress = p_i232256_6_;
    }

    public void onPress() {
        this.onPress.onPress(this);
    }

    public void onClick(double p_230982_1_, double p_230982_3_) {
        this.onPress();
    }

    public boolean keyPressed(int p_231046_1_, int p_231046_2_, int p_231046_3_) {
        if (this.active && this.visible) {
            if (p_231046_1_ != 257 && p_231046_1_ != 32 && p_231046_1_ != 335) {
                return false;
            } else {
                this.playDownSound(Minecraft.getInstance().getSoundManager());
                this.onPress();
                return true;
            }
        } else {
            return false;
        }
    }

    @OnlyIn(Dist.CLIENT)
    public interface IPressable {
        void onPress(ModButton p_onPress_1_);
    }
}
