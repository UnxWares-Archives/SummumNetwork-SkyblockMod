package fr.summumnetwork.skyblockmod.client.utils;

import fr.summumnetwork.skyblockmod.SkyblockMod;

import java.awt.*;
import java.net.URI;

public class DesktopUtils {

    public static void openWeblink(String link) {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(link));
            } else throw new Exception();
        } catch (Exception e) {
            SkyblockMod.LOGGER.error("Opening web link in your default browser is not supported !");
        }
    }
}
