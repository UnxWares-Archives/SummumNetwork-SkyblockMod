package fr.summumnetwork.skyblockmod.client;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class ClientLoader {

    private final ClientManager clientManager;
    private boolean isClientInitialized = false;
    private final HashMap<ClientInitialisationStage, ClientInitialisationCallback> clientInitialisationStages = Maps.newLinkedHashMap();
    private Iterator<Map.Entry<ClientInitialisationStage, ClientInitialisationCallback>> stageIterator;
    private ClientInitialisationStage currentInitialisationStage;
    private String customStageMessage;
    private int completedStage;
    private int currentInitialisationProgress;

    public ClientLoader(ClientManager clientManager) {
        this.clientManager = clientManager;
    }

    public void prepareClientInitialisation() {
        this.setClientInitialized(true);
        this.setCurrentInitialisationStage(ClientInitialisationStage.PREPARE_CLIENT);
        this.clientManager.setFontManager(new FontManager("Inter.ttf", 128, FontManager.Lang.FR, true, 0.0f, 10.0f, 0.0f, 30.0f));

        this.initializeClient();
    }

    public void addInitialisationStage(ClientInitialisationStage stage, ClientInitialisationCallback callback) {
        this.clientInitialisationStages.put(stage, callback);
    }

    private void initializeClient() {
        this.stageIterator = clientInitialisationStages.entrySet().iterator();
        this.setCustomStageMessage("");

        Map.Entry<ClientInitialisationStage, ClientInitialisationCallback> entry = this.stageIterator.next();
        setCurrentInitialisationStage(entry.getKey());
        entry.getValue().execute();
        int currentProgress = ++this.completedStage * 100 / clientInitialisationStages.size();

        this.setCurrentInitialisationProgress(currentProgress);
    }

    public void nextStage() {
        if (!this.stageIterator.hasNext()) return;
        this.setCustomStageMessage("");

        Map.Entry<ClientInitialisationStage, ClientInitialisationCallback> entry = this.stageIterator.next();
        setCurrentInitialisationStage(entry.getKey());
        entry.getValue().execute();
        int currentProgress = ++this.completedStage * 100 / clientInitialisationStages.size();
        this.setCurrentInitialisationProgress(currentProgress);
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

    public String getCustomStageMessage() {
        return customStageMessage;
    }

    public void setCustomStageMessage(String customStageMessage) {
        this.customStageMessage = customStageMessage;
    }

    public enum ClientInitialisationStage {

        PREPARE_CLIENT("Preparation du Client"),
        LOAD_DISCORD_INTEGRATION("Chargement de l'intégration Discord"),
        COMPILE_SHADERS("Compilation des shaders"),
        LOAD_DEBUG_FEATURES("Chargement des fonctionalités DEBUG"),
        LOAD_GAMEPLAY_MODULES("Chargement des modules"),
        LOAD_VLC("Chargement de VLC"),
        LOAD_ASSETS("Chargement des resources"),
        ;

        final String message;

        ClientInitialisationStage(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }

    @FunctionalInterface
    public interface ClientInitialisationCallback {
        void execute();
    }
}
