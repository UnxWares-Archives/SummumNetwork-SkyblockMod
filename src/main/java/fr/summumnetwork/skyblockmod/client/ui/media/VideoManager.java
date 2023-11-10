package fr.summumnetwork.skyblockmod.client.ui.media;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.media.discovery.provider.CustomDirectoryProvider;
import uk.co.caprica.vlcj.factory.MediaPlayerFactory;
import uk.co.caprica.vlcj.factory.discovery.NativeDiscovery;

import java.nio.file.Paths;

public class VideoManager {

    private final NativeDiscovery discovery;

    private MediaPlayerFactory factory;

    public VideoManager() {
        CustomDirectoryProvider.init(Paths.get("medianatives"));
        this.discovery = new NativeDiscovery();
    }

    public void init() {
        SkyblockMod.LOGGER.info("[VideoManager] Initializing video manager");

        try {
            this.factory = this.createFactory(new String[]{"--no-metadata-network-access", "--file-logging", "--logfile", "logs/vlc.log", "--logmode", "text", "--verbose", "2", "--no-quiet"});
        } catch (Exception e) {
            SkyblockMod.LOGGER.error("Failed to initialize video manager (VLC)", e);
        }
    }

    private MediaPlayerFactory createFactory(String[] vlcArgs) {
        if (this.discovery.discover()) {
            MediaPlayerFactory factory = new MediaPlayerFactory(this.discovery, vlcArgs);
            SkyblockMod.LOGGER.info("[VideoManager] Successfully loaded VLC instance from '{}' with args '{}'", this.discovery.discoveredPath(), vlcArgs);

            Runtime.getRuntime().addShutdownHook(new Thread(factory::release));

            return factory;
        }

        SkyblockMod.LOGGER.error("[VideoManager] Failed to find VLC on the system");
        throw new IllegalStateException("[VideoManager] Failed to find VLC on the system");
    }

    public boolean isReady() {
        return factory != null;
    }

    //THREADS
    private static Thread thread$basic(Runnable r) {
        Thread thread = new Thread(r);
        thread.setName("SummumNetwork-VideoLanWorker-" + thread.getId());
        thread.setContextClassLoader(Thread.currentThread().getContextClassLoader());
        thread.setUncaughtExceptionHandler(((t, e) -> SkyblockMod.LOGGER.error("[VideoManager] Failed to run {}", t.getName(), e)));
        thread.setDaemon(true);
        thread.start();
        return thread;
    }


    public static Thread thread(Runnable r) {
        return thread$basic(r);
    }

    public static Thread thread(int priority, Runnable r) {
        Thread thread = thread$basic(r);
        thread.setPriority(priority);
        return thread;
    }

    public MediaPlayerFactory getFactory() {
        return factory;
    }
}
