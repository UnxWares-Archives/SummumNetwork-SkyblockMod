package fr.summumnetwork.skyblockmod.server.monitors;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraftforge.event.TickEvent;

public class TpsMonitor {

    private static long lastTickTime = 0L;
    private static double tps = 20.00;

    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            long currentTickTime = System.currentTimeMillis();
            long elapsedMillis = currentTickTime - lastTickTime;
            lastTickTime = currentTickTime;
            tps = Math.round(Math.min(1000.0 / elapsedMillis, 20.0) * 100.0) / 100.0;
        }
    }

    public static double getServerTps() {
        return tps;
    }
}
