package fr.summumnetwork.skyblockmod.client.event;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.render.gui.island.ChooseIslandScreen;
import fr.summumnetwork.skyblockmod.core.network.impl.client2server.C2STestPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.server2client.S2CTestPacketData;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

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

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEventHandler {

    @SubscribeEvent
    public static void onGuiOpen(final GuiOpenEvent e) {
        if (e.getGui() != null && e.getGui().getNarrationMessage().contains("{SummumSkyblockMod}->GuiChooseIsland|^vyR3LvFyW@3uozM")) {
            SkyblockMod.LOGGER.info("Gui bentobox open");
            e.setCanceled(true);
            Minecraft.getInstance().setScreen(new ChooseIslandScreen());
        }
    }

    @SubscribeEvent
    public static void renderGameOverlay(final RenderGameOverlayEvent.Post e) {
        KamiManager.renderOverlay(e);
    }
}


