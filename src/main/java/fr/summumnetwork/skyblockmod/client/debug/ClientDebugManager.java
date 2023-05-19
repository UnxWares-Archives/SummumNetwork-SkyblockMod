package fr.summumnetwork.skyblockmod.client.debug;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientManager;
import fr.summumnetwork.skyblockmod.client.kami.KamiModulesRegistry;

public class ClientDebugManager {

    public void showDebugMenu() {
        if (!SkyblockMod.DEBUG_MODE) return;
        if (SkyblockMod.getClientManager().getKamiModulesManager().isModuleEnabled(KamiModulesRegistry.DEBUG_MENU.getId()))
            SkyblockMod.getClientManager().getKamiModulesManager().disableModule(KamiModulesRegistry.DEBUG_MENU.getId());
        else SkyblockMod.getClientManager().getKamiModulesManager().enableModule(KamiModulesRegistry.DEBUG_MENU.getId());
    }
}
