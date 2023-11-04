package fr.summumnetwork.skyblockmod.client.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.client.ui.video.VideoManager;
import net.minecraft.client.Minecraft;

public class GameplayManager {

    private final Minecraft minecraft;
    private final AreaManager areaManager;
    private final KamiModulesManager kamiModulesManager;
    private final VideoManager videoManager;

    public GameplayManager() {
        this.minecraft = Minecraft.getInstance();
        this.areaManager = new AreaManager(this);
        this.kamiModulesManager = new KamiModulesManager();
        this.videoManager = new VideoManager();
    }

    public void init() {
        this.areaManager.init();
        this.kamiModulesManager.loadModules();
        this.videoManager.init();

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

    public VideoManager getVideoManager() {
        return videoManager;
    }
}
