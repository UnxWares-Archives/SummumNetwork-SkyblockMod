package fr.summumnetwork.skyblockmod.client.ui.media.discovery.provider;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.core.utils.OSUtils;
import uk.co.caprica.vlcj.factory.discovery.provider.DiscoveryDirectoryProvider;

import java.nio.file.Path;
import java.nio.file.Paths;

public class CustomDirectoryProvider implements DiscoveryDirectoryProvider {

    private static Path vlcPath;

    public static void init(Path path) {
        vlcPath = path;
    }

    @Override
    public int priority() {
        return 5;
    }

    @Override
    public String[] directories() {
        final Path emptyPath = Paths.get("").toAbsolutePath();
        if (vlcPath == null) return new String[]{emptyPath.toString()};

        switch (OSUtils.getOS()) {
            case WINDOWS:
                return new String[]{vlcPath.resolve("windows").toAbsolutePath().toString()};
            case MACOS:
                return new String[]{vlcPath.resolve("mac").toAbsolutePath().toString()};
            case LINUX:
                return new String[]{vlcPath.resolve("linux").toAbsolutePath().toString()};
            default:
                return new String[]{emptyPath.toAbsolutePath().toString()};
        }
    }

    @Override
    public boolean supported() {
        return OSUtils.getOS() != OSUtils.OS.UNKNOWN;
    }
}
