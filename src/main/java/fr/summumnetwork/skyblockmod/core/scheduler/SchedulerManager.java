package fr.summumnetwork.skyblockmod.core.scheduler;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Maps;

import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SchedulerManager {

    private static final long INTERVAL = 1000;

    private final Map<Runnable, ScheduledTask> scheduledTasks;
    private final ScheduledExecutorService executorService;

    public SchedulerManager() {
        this.scheduledTasks = Maps.newHashMap();
        this.executorService = Executors.newScheduledThreadPool(1, r -> new Thread(r, "SkyblockMod-Scheduler"));
    }

    public void init() {
        this.executorService.scheduleAtFixedRate(this::update, 0, INTERVAL, TimeUnit.MILLISECONDS);
    }

    public void shutdown() {
        this.executorService.shutdown();
        this.executorService.shutdownNow();
    }

    public void update() {
        long currentMillis = System.currentTimeMillis();

        for (ScheduledTask task : scheduledTasks.values()) {
            if (!(currentMillis - task.getLastExecution() >= task.getInterval())) continue;

            task.setLastExecution(currentMillis);
            task.getRunnable().run();
        }
    }

    public void scheduleNewIntervalTask(long intervalMillis, Runnable task) {
        if (intervalMillis <= 0) throw new IllegalArgumentException("Interval must be grater than 0 !");
        this.scheduledTasks.put(task, new ScheduledTask(intervalMillis, task));
    }

    public void scheduleNewDelayedTask(long delayMillis, Runnable task) {
        if (delayMillis <= 0) throw new IllegalArgumentException("Interval must be grater than 0 !");
        this.executorService.schedule(task, delayMillis, TimeUnit.MILLISECONDS);
    }

    private static class ScheduledTask {

        private final long interval;
        private final Runnable runnable;
        private long lastExecution;

        public ScheduledTask(long interval, Runnable runnable) {
            this.interval = interval;
            this.runnable = runnable;
            this.lastExecution = 0;
        }

        public long getInterval() {
            return interval;
        }

        public Runnable getRunnable() {
            return runnable;
        }

        public long getLastExecution() {
            return lastExecution;
        }

        public void setLastExecution(long lastExecution) {
            this.lastExecution = lastExecution;
        }
    }
}
