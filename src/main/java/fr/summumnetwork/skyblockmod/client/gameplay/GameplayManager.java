package fr.summumnetwork.skyblockmod.client.gameplay;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.abilities.AbilitiesManager;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.gameplay.blocks.sound_remover.SoundRemoverManager;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.client.ui.media.VideoManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.Sound;
import net.minecraft.client.gui.screen.ConnectingScreen;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.multiplayer.ServerData;

import java.util.ArrayList;
import java.util.List;

public class GameplayManager {

    private final Minecraft minecraft;
    private final AreaManager areaManager;
    private final KamiModulesManager kamiModulesManager;
    private final VideoManager videoManager;
    private final AbilitiesManager abilitiesManager;
    private final SoundRemoverManager soundRemoverManager;
    public List<Sound> sounds = new ArrayList<>();

    private ConnectingScreen connectingScreen;

    public GameplayManager() {
        this.minecraft = Minecraft.getInstance();
        this.areaManager = new AreaManager(this);
        this.kamiModulesManager = new KamiModulesManager();
        this.videoManager = new VideoManager();
        this.abilitiesManager = new AbilitiesManager();
        this.soundRemoverManager = new SoundRemoverManager(this);
    }

    public void init() {
        this.areaManager.init();
        this.kamiModulesManager.loadModules();
    }

    public void joinServer() {
        this.joinServer(new ServerData("SummumNetwork", "localhost", false));
    }

    public void joinServer(ServerData data) {
        this.connectingScreen = new ConnectingScreen(new MainMenuScreen(), this.minecraft, data);

        this.minecraft.displayGuiScreen(this.connectingScreen);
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

    public ConnectingScreen getConnectingScreen() {
        return connectingScreen;
    }

    public SoundRemoverManager getSoundRemoverManager() {
        return soundRemoverManager;
    }

    public List<Sound> getSounds() {
        return sounds;
    }
}
