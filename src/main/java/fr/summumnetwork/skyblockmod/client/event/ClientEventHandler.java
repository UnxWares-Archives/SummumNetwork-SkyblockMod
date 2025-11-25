package fr.summumnetwork.skyblockmod.client.event;

import fr.summumnetwork.skyblockmod.SkyblockConstants;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mod.EventBusSubscriber(modid = SkyblockConstants.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEventHandler {

    @SubscribeEvent
    public static void onLoggedOut(final ClientPlayerNetworkEvent.LoggedOutEvent e) {
        //ClientProxy.getAreaManager().onLoggedOut();
    }

    @SubscribeEvent
    public static void onWorldRender(final RenderWorldLastEvent e) {
        //AreaHighlightRenderer.onWorldRender(e);
    }
}


