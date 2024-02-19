package fr.summumnetwork.skyblockmod.mixins.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.font.FontRenderer;
import fr.summumnetwork.skyblockmod.client.ui.gui.utils.LoadingGuiUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.ConnectingScreen;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.awt.*;

@Mixin(ConnectingScreen.class)
public class MixinConnectingScreen {

    private static final UITexture BACKGROUND = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/background/loading_background1.png"), 1920, 1080);

    @Shadow private ITextComponent field_209515_s;

    @Inject(at = @At(value = "HEAD"), method = "render", cancellable = true)
    public void render(MatrixStack p_230430_1_, int p_230430_2_, int p_230430_3_, float p_230430_4_, CallbackInfo ci) {
        ci.cancel();

        LoadingGuiUtils.renderLoadingGui(p_230430_1_, BACKGROUND, this.field_209515_s);
    }
}
