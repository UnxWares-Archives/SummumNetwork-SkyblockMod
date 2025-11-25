package fr.summumnetwork.skyblockmod.mixins.client;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.core.enums.WeatherType;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public abstract class MixinClientWorld {

    /*@Inject(at = @At(value = "HEAD"), method = "getRainStrength", cancellable = true)
    public void getRainStrength(CallbackInfoReturnable<Float> cir) {
        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        if (areaManager.getCurrentArea() != null && areaManager.getCurrentArea().isOverrideWeather())
            cir.setReturnValue(areaManager.getCurrentArea().getWeather() == WeatherType.RAIN || areaManager.getCurrentArea().getWeather() == WeatherType.THUNDER ? 1f : 0f);
    }

    @Inject(at = @At(value = "HEAD"), method = "getThunderStrength", cancellable = true)
    public void getThunderStrength(CallbackInfoReturnable<Float> cir) {
        final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

        if (areaManager.getCurrentArea() != null && areaManager.getCurrentArea().isOverrideWeather())
            cir.setReturnValue(areaManager.getCurrentArea().getWeather() == WeatherType.THUNDER ? 1f : 0f);
    }

    @Mixin(ClientWorld.ClientWorldInfo.class)
    public static class MixinClientWorldInfo {
        @Inject(at = @At(value = "HEAD"), method = "getDayTime", cancellable = true)
        public void getDayTime(CallbackInfoReturnable<Long> cir) {
            final AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();

            if (areaManager.getCurrentArea() != null && areaManager.getCurrentArea().isOverrideTime())
                cir.setReturnValue(areaManager.getCurrentArea().getTime());
        }
    }*/
}
