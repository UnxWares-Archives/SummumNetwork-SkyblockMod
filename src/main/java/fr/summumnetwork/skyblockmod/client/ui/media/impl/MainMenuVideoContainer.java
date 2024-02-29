package fr.summumnetwork.skyblockmod.client.ui.media.impl;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.client.ui.gui.containers.CustomMainMenuGui;
import fr.summumnetwork.skyblockmod.client.ui.media.UIVideoContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.util.text.TranslationTextComponent;

import java.nio.file.Paths;

public class MainMenuVideoContainer extends UIVideoContainer {

    public MainMenuVideoContainer() {
        super(new TranslationTextComponent("video.skyblockmod.main_menu"), String.format("file:///%s", Paths.get("assets/media/main_menu.mp4").toAbsolutePath()), true, true);
    }

    @Override
    protected void initContainer() {
        this.setCustomVolume(1);
    }

    @Override
    public void closeScreen() {
        super.closeScreen();
        Minecraft.getInstance().displayGuiScreen(new CustomMainMenuGui());
    }

    @Override
    public double getScaleFactor() {
        return 1;
    }
}
