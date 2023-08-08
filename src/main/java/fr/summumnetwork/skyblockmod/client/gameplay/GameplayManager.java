package fr.summumnetwork.skyblockmod.client.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesManager;

public class GameplayManager {

    private final KamiModulesManager kamiModulesManager = new KamiModulesManager();

    public void init() {
        kamiModulesManager.loadModules();

        SkyblockMod.getClientManager().getClientLoader().nextStage();
    }

    public KamiModulesManager getKamiModulesManager() {
        return kamiModulesManager;
    }
}
