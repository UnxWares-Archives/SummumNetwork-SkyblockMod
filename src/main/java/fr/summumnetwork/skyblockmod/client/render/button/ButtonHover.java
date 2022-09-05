package fr.summumnetwork.skyblockmod.client.render.button;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.render.gui.island.GuiChooseIsland;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.LogicalSidedProvider;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

public class ButtonHover extends ModButton {
    static ResourceLocation buttonTexture = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/button/hover.png");
    static ITextComponent textComponent = new StringTextComponent("");
    static int buttonXSize = 50;
    static int buttonYSize = 50;
    static int textureXDrawPoint = 51;
    static int textureYDrawPoint;
    static int textureXDrawPointOnHover;
    static int textureYDrawPointOnHover = textureYDrawPoint;

    public ButtonHover(int XDrawPoint, int YDrawPoint, ModButton.IPressable callback) {
        super(XDrawPoint, YDrawPoint, buttonXSize, buttonYSize, textureXDrawPoint, textureYDrawPoint,
                textureXDrawPointOnHover, textureYDrawPointOnHover, buttonTexture, textComponent, callback);

    }
}
