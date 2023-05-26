package fr.summumnetwork.skyblockmod.server.clearlag;

import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.server.ServerManager;
import net.minecraft.entity.player.PlayerEntity;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ClearLagTimer {

    public static void init(){
        final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        final Runnable runnable = new Runnable() {
            int time = 900;

            @Override
            public void run() {
                if (time > 0) {
                    time--;
                }
                if (time == 30 || time == 15) {
                    for (PlayerEntity players : ServerManager.getServer().getPlayerList().getPlayers()){
                        PlayerUtils.showInformationInChat(players, "§6§lSummum§r§lNetwork §r§7-> §rLes entités seront supprimés dans §6" + time + " secondes !");
                    }
                }
                if (time <= 0) {
                    ClearLagManager.clear();
                    time = 900;
                }
            }
        };
        scheduler.scheduleAtFixedRate(runnable, 0, 1, TimeUnit.SECONDS);
    }
}
