package fr.summumnetwork.skyblockmod.client.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesManager;
import net.minecraft.client.Minecraft;

public class GameplayManager {

    private final Minecraft minecraft;
    private final AreaManager areaManager;
    private final KamiModulesManager kamiModulesManager;

    public GameplayManager() {
        this.minecraft = Minecraft.getInstance();
        this.areaManager = new AreaManager(this);
        this.kamiModulesManager = new KamiModulesManager();
    }

    public void init() {
        this.areaManager.init();
        this.kamiModulesManager.loadModules();

        SkyblockMod.getClientManager().getClientLoader().nextStage();
    }

    public Minecraft getMinecraft() {
        return minecraft;
    }

    public AreaManager getAreaManager() {
        return areaManager;
    }

    public KamiModulesManager getKamiModulesManager() {
        return kamiModulesManager;
    }
}
