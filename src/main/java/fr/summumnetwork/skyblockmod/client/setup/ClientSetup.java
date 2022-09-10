package fr.summumnetwork.skyblockmod.client.setup;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.render.gui.ConvertScreen;
import fr.summumnetwork.skyblockmod.client.util.DiscordUtils;
import fr.summumnetwork.skyblockmod.client.util.WindowUtils;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import fr.summumnetwork.skyblockmod.core.init.ModContainers;
import net.minecraft.client.gui.ScreenManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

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

@OnlyIn(Dist.CLIENT)
public class ClientSetup {
    public static final DiscordUtils discordUtils = new DiscordUtils();
    public static final WindowUtils windowUtils = new WindowUtils();

    public static void init(FMLClientSetupEvent event) {
        SkyblockMod.LOGGER.info("Client side Initialization");

        discordUtils.init();
        windowUtils.init();

        ScreenManager.register(ModContainers.CONVERT.get(), ConvertScreen::new);
    }
}
