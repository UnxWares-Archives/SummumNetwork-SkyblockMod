package fr.summumnetwork.skyblockmod.client.event;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.gameplay.keybindings.KeybindingHandler;
import fr.summumnetwork.skyblockmod.client.ui.UIContainer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEventHandler {

    private static final GameplayManager gameplayManager = SkyblockMod.getClientManager().getGameplayManager();

    @SubscribeEvent
    public static void onKeybindingHandle(final InputEvent.KeyInputEvent e) {
        KeybindingHandler.handleKeybinding(e);
    }

    @SubscribeEvent
    public static void onRenderOverlay(final RenderGameOverlayEvent.Pre e) {
        gameplayManager.getKamiModulesManager().renderGameOverlay(e);
    }

    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent e) {
        gameplayManager.getAreaManager().onClientTick(e);

        final Minecraft mc = Minecraft.getInstance();
        if (mc.screen instanceof UIContainer) {
            final UIContainer container = (UIContainer) mc.screen;
            container.update();
        }
    }
}


