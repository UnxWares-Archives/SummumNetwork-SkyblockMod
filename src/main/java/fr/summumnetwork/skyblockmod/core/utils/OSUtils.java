package fr.summumnetwork.skyblockmod.core.utils;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class OSUtils {

    public static OS os;

    public enum OS {
        WINDOWS, MACOS, LINUX, UNKNOWN
    }

    public static OS getOS() {
        if (os != null) return os;
        final String osName = System.getProperty("os.name").toLowerCase();

        if (osName.contains("mac")) {
            os = OS.MACOS;
        } else if (osName.contains("win")) {
            os = OS.WINDOWS;
        } else if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
            os = OS.LINUX;
        } else {
            os = OS.UNKNOWN;
        }

        return os;
    }
}
