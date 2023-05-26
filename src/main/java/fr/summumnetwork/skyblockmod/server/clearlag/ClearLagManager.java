package fr.summumnetwork.skyblockmod.server.clearlag;

public class ClearLagManager {

    public static void init() {
        ClearLagTimer.init();
    }
    public static void clear() {
        new ClearLagActions();
    }
}
