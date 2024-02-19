package fr.summumnetwork.skyblockmod.client.event;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.gameplay.keybindings.KeybindingHandler;
import fr.summumnetwork.skyblockmod.client.render.AreaHighlightRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.network.NetworkEvent;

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
    public static void onLoggedOut(final ClientPlayerNetworkEvent.LoggedOutEvent e) {
        gameplayManager.getAreaManager().onLoggedOut();
    }

    @SubscribeEvent
    public static void onWorldRender(final RenderWorldLastEvent e) {
        AreaHighlightRenderer.onWorldRender(e);
    }
}


