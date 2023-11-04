package fr.summumnetwork.skyblockmod.client.gameplay.keybindings;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.video.VideoLanScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;

public class KeybindingHandler {

    public static void handleKeybinding(InputEvent.KeyInputEvent e) {
        if (KeybindingRegistry.KAMI_MAIN_SCREEN.consumeClick()) SkyblockMod.getClientManager().getGameplayManager().getKamiModulesManager().showKamiMainScreen();
        if (KeybindingRegistry.DEBUG_MENU.consumeClick()) SkyblockMod.getClientManager().getClientDebugManager().showDebugMenu();
        if (KeybindingRegistry.SHADER_GUI.consumeClick())  Minecraft.getInstance().setScreen(new VideoLanScreen("file:///C:\\Users\\david\\Videos\\maquette.mp4", 100, false));
        SkyblockMod.getClientManager().getClientDebugManager().handleKey(e);
    }
}
