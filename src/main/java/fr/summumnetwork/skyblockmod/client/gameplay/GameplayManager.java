package fr.summumnetwork.skyblockmod.client.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.client.gameplay.abilities.AbilitiesManager;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.client.ui.media.VideoManager;
import net.minecraft.client.Minecraft;

public class GameplayManager {

    private final Minecraft minecraft;
    private final AreaManager areaManager;
    private final KamiModulesManager kamiModulesManager;
    private final VideoManager videoManager;
    private final AbilitiesManager abilitiesManager;

    public GameplayManager() {
        this.minecraft = Minecraft.getInstance();
        this.areaManager = new AreaManager(this);
        this.kamiModulesManager = new KamiModulesManager();
        this.videoManager = new VideoManager();
        this.abilitiesManager = new AbilitiesManager();
    }

    public void init() {
        this.areaManager.init();
        this.kamiModulesManager.loadModules();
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

    public VideoManager getVideoManager() {
        return videoManager;
    }

    public AbilitiesManager getAbilitiesManager() {
        return abilitiesManager;
    }
}
