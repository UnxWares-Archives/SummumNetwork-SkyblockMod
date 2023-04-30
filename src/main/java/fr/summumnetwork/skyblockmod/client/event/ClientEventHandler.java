package fr.summumnetwork.skyblockmod.client.event;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.client.kami.KamiManager;
import fr.summumnetwork.skyblockmod.client.render.font.FontManager;
import fr.summumnetwork.skyblockmod.client.render.font.FontRenderer;
import fr.summumnetwork.skyblockmod.client.render.gui.island.ChooseIslandScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

import java.awt.*;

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

    private static boolean isFontInit = false;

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

        if (!isFontInit) {
            isFontInit = true;
            ClientManager.setFontManager(new FontManager("Segoe UI.ttf", 128, FontManager.Lang.FR, true, 0.0f, 10.0f, 0.0f));
        }

        FontRenderer.drawString(e.getMatrixStack(), ClientManager.getFontManager(), "Hey !", 20, 100, 0.4f, Color.WHITE);
    }
}


