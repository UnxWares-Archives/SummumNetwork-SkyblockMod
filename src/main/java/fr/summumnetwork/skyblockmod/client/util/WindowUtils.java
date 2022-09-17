package fr.summumnetwork.skyblockmod.client.util;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.modules.KamiFPSModule;
import net.minecraft.client.MainWindow;
import net.minecraft.client.Minecraft;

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

public class WindowUtils {

    private MainWindow window = Minecraft.getInstance().getWindow();
    public static Thread t;

    public void init() {

        t = new Thread( () -> {
            try {
                while (true) {
                    String playerName = "";

                    try {
                        playerName = "• " + Minecraft.getInstance().player.getGameProfile().getName();
                    } catch (Exception e) {  }

                    window.setTitle("SummumNetwork Skyblock - Dev " + playerName);
                    Thread.sleep(5000L);
                }
            } catch (InterruptedException ignored) {}
        }, "ModWindow-Thread");
    }
}