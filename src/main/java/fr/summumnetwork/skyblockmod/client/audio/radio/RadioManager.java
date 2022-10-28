package fr.summumnetwork.skyblockmod.client.audio.radio;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Objects;

public class RadioManager {

    private static Player player;
    private static Thread thread;

    public static void start() {
        if (isRunning()) return;

        setStream();

        Objects.requireNonNull(player);

        thread = new Thread(() -> {
            try {
                player.play();
            } catch (JavaLayerException e) {
                e.printStackTrace();
                SkyblockMod.LOGGER.error("Could not stream radio");
            }
        }, "Audio-Thread");
        thread.start();
    }

    public static void stop() {
        if (isRunning()) {
            thread.interrupt();
            thread = null;

            if (player != null) {
                player.close();
            }
        }
    }

    private static void setStream() {
        try {
            final InputStream stream = new URL("https://player.summum-network.net/").openStream();

            player = new Player(stream);
        } catch (IOException | JavaLayerException e) {
            SkyblockMod.LOGGER.error("Unable to setup stream for radio");
        }
    }

    public static boolean isRunning() {
        return thread != null;
    }

}
