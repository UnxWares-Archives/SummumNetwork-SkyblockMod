package fr.summumnetwork.skyblockmod.client.kami;

import net.minecraftforge.client.event.RenderGameOverlayEvent;

public interface IKamiModule {

    void onLoad();
    void onUnload();
    default void renderOverlay(RenderGameOverlayEvent.Post e) {}
    String getId();
    KamiModuleSettings getDefaultSettings();
}
