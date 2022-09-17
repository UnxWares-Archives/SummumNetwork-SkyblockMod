package fr.summumnetwork.skyblockmod.client.kami.modules;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;


public class KamiFPSModule implements IKamiModule, IKamiSettings {

    public enum Settings {
        BG_RED();
    }
    @Override
    public String getModuleName() {
        return "KamiFPSModule";
    }

    @Override
    public void registerSettings() {
        SkyblockMod.LOGGER.info(getModuleName() + ": Loading settings");
        getModuleSettings().put(Settings.BG_RED, false);
    }

    @Override
    public void renderOverlay(RenderGameOverlayEvent.Post e) {
        if (getModuleSettings().get(Settings.BG_RED))
            renderResource(e, new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/btn.png"), 0, 0, 0, 0, 50, 15);
        else renderResource(e, new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/btn.png"), 0, 0, 0, 60, 50, 15);
        renderString(e, 5, 5, Minecraft.getInstance().fpsString.split("T")[0]);
    }
}
