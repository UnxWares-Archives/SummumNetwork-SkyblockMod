package fr.summumnetwork.skyblockmod.client.kami;

import net.minecraftforge.client.event.RenderGameOverlayEvent;

public interface IKamiModule {

    void onLoad();
    void onUnload();
    default void renderOverlay(RenderGameOverlayEvent.Pre e) {}
    String getId();
    KamiModuleSettings getDefaultSettings();
}
