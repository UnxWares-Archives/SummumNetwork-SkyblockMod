package fr.summumnetwork.skyblockmod.client.gameplay.keybindings;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraftforge.client.event.InputEvent;

public class KeybindingHandler {

    public static void handleKeybinding(InputEvent.KeyInputEvent e) {
        if (KeybindingRegistry.KAMI_MAIN_SCREEN.consumeClick()) SkyblockMod.getClientManager().getGameplayManager().getKamiModulesManager().showKamiMainScreen();
        if (KeybindingRegistry.DEBUG_MENU.consumeClick()) SkyblockMod.getClientManager().getClientDebugManager().showDebugMenu();

        SkyblockMod.getClientManager().getClientDebugManager().handleKey(e);
    }
}
