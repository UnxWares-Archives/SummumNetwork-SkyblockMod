package fr.summumnetwork.skyblockmod.server.events;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.server.monitors.TpsMonitor;
import net.minecraftforge.event.TickEvent;

public class ServerTickHandler {

    public static void onServerTick(final TickEvent.ServerTickEvent e) {
        TpsMonitor.onServerTick(e);
    }
}
