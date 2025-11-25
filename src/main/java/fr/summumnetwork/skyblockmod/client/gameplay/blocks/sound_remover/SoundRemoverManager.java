package fr.summumnetwork.skyblockmod.client.gameplay.blocks.sound_remover;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientProxy;
import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.SoundRemoverGui;
import fr.summumnetwork.skyblockmod.common.tiles.SoundRemoverTile;
import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.Sound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class SoundRemoverManager {

    private final GameplayManager gameplayManager;

    public SoundRemoverManager(GameplayManager gameplayManager){
        this.gameplayManager = gameplayManager;
    }

    public void showMainMenu(SoundRemoverType soundRemoverType){
        this.gameplayManager.getMinecraft().setScreen(new SoundRemoverGui(soundRemoverType, this));
    }

    public List<Sound> getFilteredSounds(){
        return ClientProxy.getInstance().sounds.stream().filter(sound -> !sound.getLocation().getPath().startsWith("ui") && !sound.getLocation().getPath().startsWith("music")).collect(Collectors.toList());
    }

    public Map<String, List<Sound>> getAssignedName(){
        Pattern pattern = Pattern.compile("/(\\w+)/");
        Map<String, List<Sound>> groupedResources = new HashMap<>();
        for (Sound sound : this.getFilteredSounds()) {
            Matcher matcher = pattern.matcher(sound.getLocation().getPath());
            if (matcher.find()) {
                String groupName = matcher.group(1).substring(0, 1).toUpperCase() + matcher.group(1).substring(1);

                groupedResources.putIfAbsent(groupName, new ArrayList<>());

                groupedResources.get(groupName).add(sound);
            }
        }
        for (Map.Entry<String, List<Sound>> entry : groupedResources.entrySet()) {
            System.out.println("Group: " + entry.getKey());
            System.out.println("Resources: " + entry.getValue());
        }
        return null;
    }

    public static boolean isSoundMatch(ISound iSound, Sound sound) {
        Sound isound = iSound.getSound();
        return isound.equals(sound);
    }
}
