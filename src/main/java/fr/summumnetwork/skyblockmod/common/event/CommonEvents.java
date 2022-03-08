package fr.summumnetwork.skyblockmod.common.event;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class CommonEvents {
}
