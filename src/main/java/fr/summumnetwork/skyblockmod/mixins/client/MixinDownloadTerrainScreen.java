package fr.summumnetwork.skyblockmod.mixins.client;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.basemod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.SkyblockConstants;
import fr.summumnetwork.skyblockmod.client.ui.gui.utils.LoadingGuiUtils;
import net.minecraft.client.gui.screen.DownloadTerrainScreen;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DownloadTerrainScreen.class)
public class MixinDownloadTerrainScreen {

    private static final UITexture BACKGROUND = new UITexture(new ResourceLocation(SkyblockConstants.MOD_ID, "textures/gui/background/loading1.png"), 1920, 1080);

    @Shadow @Final private static ITextComponent DOWNLOADING_TERRAIN_TEXT;

    @Inject(at = @At(value = "HEAD"), method = "render", cancellable = true)
    public void render(MatrixStack p_230430_1_, int p_230430_2_, int p_230430_3_, float p_230430_4_, CallbackInfo ci) {
        ci.cancel();

        LoadingGuiUtils.renderLoadingGui(p_230430_1_, BACKGROUND, DOWNLOADING_TERRAIN_TEXT);
    }
}
