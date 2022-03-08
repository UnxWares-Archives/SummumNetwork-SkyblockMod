package fr.summumnetwork.skyblockmod;

import fr.summumnetwork.skyblockmod.core.utils.DiscordUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("summumskyblockmod")
public class SkyblockMod {

    public static final Logger LOGGER = LogManager.getLogger();
    public static final String MOD_ID = "summumskyblockmod";

    public static final Boolean IN_DEV = true;

    public DiscordUtils discordUtils = new DiscordUtils();

    public SkyblockMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);

        MinecraftForge.EVENT_BUS.register(this);

        discordUtils.init();
    }

    private void setup(final FMLCommonSetupEvent event) {
    }
}
