package fr.summumnetwork.skyblockmod.client.kami.modules;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.Map;

public interface IKamiModule {
    public String getModuleName();
    public void renderOverlay(RenderGameOverlayEvent.Post e);

    public default void renderString(RenderGameOverlayEvent.Post e, int x, int y, String stringContent, Color color) {
        Screen.drawString(e.getMatrixStack(), Minecraft.getInstance().font, stringContent, x, y, color.getRGB());
    }
    public default void renderString(RenderGameOverlayEvent.Post e, int x, int y, String stringContent) {
        Screen.drawString(e.getMatrixStack(), Minecraft.getInstance().font, stringContent, x, y, Color.WHITE.getRGB());
    }

    public default void renderResource(RenderGameOverlayEvent.Post e, ResourceLocation resource, int x, int y, int resourceStartX, int resourceStartY, int xSize, int ySize) {
        Minecraft.getInstance().getTextureManager().bind(resource);
        Screen.blit(e.getMatrixStack(), x, y, 0, resourceStartX, resourceStartY, xSize, ySize, 256, 256);
    }
}
