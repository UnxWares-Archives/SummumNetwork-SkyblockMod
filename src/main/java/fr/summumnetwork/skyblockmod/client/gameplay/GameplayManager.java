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
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.Sound;
import net.minecraft.client.gui.screen.ConnectingScreen;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.multiplayer.ServerData;

import java.util.ArrayList;
import java.util.List;

public class GameplayManager {

    private final Minecraft minecraft;
    private final AbilitiesManager abilitiesManager;
    private final SoundRemoverManager soundRemoverManager;


    public GameplayManager() {
        this.minecraft = Minecraft.getInstance();
        this.abilitiesManager = new AbilitiesManager();
        this.soundRemoverManager = new SoundRemoverManager(this);
    }

    public void init() {
    }

    public Minecraft getMinecraft() {
        return minecraft;
    }

    public AbilitiesManager getAbilitiesManager() {
        return abilitiesManager;
    }

    public SoundRemoverManager getSoundRemoverManager() {
        return soundRemoverManager;
    }
}
