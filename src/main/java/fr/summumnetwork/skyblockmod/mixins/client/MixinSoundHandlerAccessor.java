package fr.summumnetwork.skyblockmod.mixins.client;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientProxy;
import net.minecraft.client.audio.*;
import net.minecraft.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Map;

@Mixin(SoundHandler.Loader.class)
public class MixinSoundHandlerAccessor {

    @Final
    @Shadow
    private final Map<ResourceLocation, SoundEventAccessor> registry = Maps.newHashMap();

    /**
     * @author Warmadon
     * @reason Get All Sound
     */
    @Overwrite
    private void handleRegistration(ResourceLocation p_217944_1_, SoundList p_217944_2_, IResourceManager p_217944_3_) {
        SoundEventAccessor soundeventaccessor = registry.get(p_217944_1_);
        boolean flag = soundeventaccessor == null;
        if (flag || p_217944_2_.isReplace()) {
            if (!flag) {
                SkyblockMod.getInstance().getLogger().debug("Replaced sound event location {}", p_217944_1_);
            }

            soundeventaccessor = new SoundEventAccessor(p_217944_1_, p_217944_2_.getSubtitle());
            this.registry.put(p_217944_1_, soundeventaccessor);
        }

        for (final Sound sound : p_217944_2_.getSounds()) {
            ClientProxy.getInstance().sounds.add(sound);
            final ResourceLocation resourcelocation = sound.getLocation();
            ISoundEventAccessor<Sound> isoundeventaccessor;
            switch (sound.getType()) {
                case FILE:
                    if (!validateSoundResource(sound, p_217944_1_, p_217944_3_)) {
                        continue;
                    }

                    isoundeventaccessor = sound;
                    break;
                case SOUND_EVENT:
                    isoundeventaccessor = new ISoundEventAccessor<Sound>() {
                        public int getWeight() {
                            SoundEventAccessor soundeventaccessor1 = registry.get(resourcelocation);
                            return soundeventaccessor1 == null ? 0 : soundeventaccessor1.getWeight();
                        }

                        public Sound getSound() {
                            SoundEventAccessor soundeventaccessor1 = registry.get(resourcelocation);
                            if (soundeventaccessor1 == null) {
                                return SoundHandler.EMPTY_SOUND;
                            } else {
                                Sound sound1 = soundeventaccessor1.getSound();
                                return new Sound(sound1.getLocation().toString(), sound1.getVolume() * sound.getVolume(), sound1.getPitch() * sound.getPitch(), sound.getWeight(), Sound.Type.FILE, sound1.shouldStream() || sound.shouldStream(), sound1.shouldPreload(), sound1.getAttenuationDistance());
                            }
                        }

                        public void preloadIfRequired(SoundEngine p_217867_1_) {
                            SoundEventAccessor soundeventaccessor1 = registry.get(resourcelocation);
                            if (soundeventaccessor1 != null) {
                                soundeventaccessor1.preloadIfRequired(p_217867_1_);
                            }
                        }
                    };
                    break;
                default:
                    throw new IllegalStateException("Unknown SoundEventRegistration type: " + sound.getType());
            }

            soundeventaccessor.addSound(isoundeventaccessor);
        }


    }

    private static boolean validateSoundResource(Sound p_215292_0_, ResourceLocation p_215292_1_, IResourceManager p_215292_2_) {
        ResourceLocation resourcelocation = p_215292_0_.getPath();
        if (!p_215292_2_.hasResource(resourcelocation)) {
            SkyblockMod.getInstance().getLogger().warn("File {} does not exist, cannot add it to event {}", resourcelocation, p_215292_1_);
            return false;
        } else {
            return true;
        }
    }
}
