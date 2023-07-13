package fr.summumnetwork.skyblockmod.client;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.client.rendering.font.FontManager;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class ClientLoader {

    private final ClientManager clientManager;
    private boolean isClientInitialized = false;
    private final HashMap<ClientInitialisationStage, ClientInitialisationCallback> clientInitialisationStages = Maps.newLinkedHashMap();
    private ClientInitialisationStage currentInitialisationStage;
    private int currentInitialisationProgress;

    public ClientLoader(ClientManager clientManager) {
        this.clientManager = clientManager;
    }

    public void prepareClientInitialisation() {
        this.setClientInitialized(true);
        this.setCurrentInitialisationStage(ClientInitialisationStage.PREPARE_CLIENT);
        this.clientManager.setFontManager(new FontManager("Segoe UI.ttf", 128, FontManager.Lang.FR, true, 0.0f, 10.0f, 0.0f));

        this.initializeClient();
    }

    public void addInitialisationStage(ClientInitialisationStage stage, ClientInitialisationCallback callback) {
        this.clientInitialisationStages.put(stage, callback);
    }

    private void initializeClient() {
        Timer timer = new Timer();
        final AtomicInteger completedStages = new AtomicInteger(0);

        timer.schedule(new TimerTask() {
            final Iterator<Map.Entry<ClientInitialisationStage, ClientInitialisationCallback>> iterator = clientInitialisationStages.entrySet().iterator();
            @Override
            public void run() {
                if (iterator.hasNext()) {
                    Map.Entry<ClientInitialisationStage, ClientInitialisationCallback> entry = iterator.next();
                    setCurrentInitialisationStage(entry.getKey());
                    entry.getValue().execute();
                    int currentProgress = completedStages.incrementAndGet() * 100 / clientInitialisationStages.size();
                    setCurrentInitialisationProgress(currentProgress);
                }
            }
        }, 0, 1000);
    }


    public boolean isClientInitialized() {
        return this.isClientInitialized;
    }

    public void setClientInitialized(boolean clientInitialized) {
        this.isClientInitialized = clientInitialized;
    }

    private void setCurrentInitialisationStage(ClientInitialisationStage currentInitialisationStage) {
        this.currentInitialisationStage = currentInitialisationStage;
    }

    public ClientInitialisationStage getCurrentInitialisationStage() {
        return currentInitialisationStage;
    }

    private void setCurrentInitialisationProgress(int currentInitialisationProgress) {
        this.currentInitialisationProgress = currentInitialisationProgress;
    }

    public int getCurrentInitialisationProgress() {
        return currentInitialisationProgress;
    }
}
