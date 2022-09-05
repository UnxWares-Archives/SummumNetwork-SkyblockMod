package fr.summumnetwork.skyblockmod.client.event;

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.render.gui.island.GuiChooseIsland;
import fr.summumnetwork.skyblockmod.client.setup.ClientSetup;
import fr.summumnetwork.skyblockmod.core.utils.Constants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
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

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onGuiOpen(final GuiOpenEvent e) {
        if (e.getGui() != null && e.getGui().getNarrationMessage().contains("{SummumSkyblockMod}->GuiChooseIsland|^vyR3LvFyW@3uozM")) {
            SkyblockMod.LOGGER.info("Gui bentobox open");
            e.setCanceled(true);
            Minecraft.getInstance().setScreen(new GuiChooseIsland());
        }
    }
}


