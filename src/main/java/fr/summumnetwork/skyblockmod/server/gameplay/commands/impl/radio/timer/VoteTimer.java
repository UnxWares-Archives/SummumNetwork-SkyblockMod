package fr.summumnetwork.skyblockmod.server.gameplay.commands.impl.radio.timer;

import net.minecraft.entity.player.ServerPlayerEntity;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import static java.util.concurrent.TimeUnit.SECONDS;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class VoteTimer {
    public static void init(ServerPlayerEntity player, Integer id, String title, String author, String path) {

        final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

        final Runnable runnable = new Runnable() {
            int time = 901;

            public void run() {
                if(time > 0) {
                    time--;
                }

            }
        };
        scheduler.scheduleAtFixedRate(runnable, 0, 1, SECONDS);
    }
}
