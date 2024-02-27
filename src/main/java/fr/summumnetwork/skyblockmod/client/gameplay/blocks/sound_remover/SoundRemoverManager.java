package fr.summumnetwork.skyblockmod.client.gameplay.blocks.sound_remover;

import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.SoundRemoverGui;

public class SoundRemoverManager {

    private final GameplayManager gameplayManager;

    public SoundRemoverManager(GameplayManager gameplayManager){
        this.gameplayManager = gameplayManager;
    }

    public void showMainMenu(){
        this.gameplayManager.getMinecraft().displayGuiScreen(new SoundRemoverGui());
    }
}
