package fr.summumnetwork.skyblockmod.client.ui.media;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.client.ui.media.UIVideoContainer;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.CustomMainMenuGui;
import net.minecraft.client.Minecraft;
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
    public void onClose() {
        super.onClose();
        Minecraft.getInstance().setScreen(new CustomMainMenuGui());
    }

    @Override
    public double getScaleFactor() {
        return 1;
    }
}
