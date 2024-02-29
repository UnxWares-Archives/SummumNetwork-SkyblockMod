package fr.summumnetwork.skyblockmod.client;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.CustomMainMenuGui;
import fr.summumnetwork.skyblockmod.client.ui.media.impl.MainMenuVideoContainer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;

import java.time.Duration;
import java.time.Instant;

public class ClientBootstrap {

    private final ClientManager clientManager;

    private boolean isClientInitialized;
    private Step currentStep;
    private String currentStepInformation;
    private boolean clientResourceLoadingFinished;

    public ClientBootstrap(ClientManager clientManager) {
        this.clientManager = clientManager;
    }

    public void init() {
    }

    public void bootstrapRender() {
        this.setCurrentStep(Step.PREPARE);
        this.prepareClientRender();

        this.clientResourceLoadingFinished = false;
        this.bootstrap();
    }

    public void bootstrap() {
        Minecraft.getInstance().getMainWindow().setWindowTitle("SummumNetwork Skyblock • Chargement du jeu...");

        new Thread(() -> {
            SkyblockMod.LOGGER.info("[ClientBootstrap] Bootstrapping client...");

            this.setCurrentStep(Step.LOADING_SYSTEMS);
            this.setCurrentStepInformation("");
            this.loadSystems();

            this.setCurrentStep(Step.LOADING_CLIENT);
            this.setCurrentStepInformation("");
            this.loadClient();

             this.setCurrentStep(Step.RELOADING_RESOURCES);
            this.setCurrentStepInformation("");
            this.setClientInitialized(true);
        }).start();
    }

    private void prepareClientRender() {
        SkyblockMod.LOGGER.info("[ClientBootstrap] Preparing client...");

        this.setCurrentStepInformation(StepInformation.LOADING_FONTS.getText().getString());
        this.clientManager.loadFontManager();

        this.setCurrentStepInformation(StepInformation.COMPILING_SHADERS.getText().getString());
        this.clientManager.getShaderManager().init();
    }

    private void loadSystems() {
        SkyblockMod.LOGGER.info("[ClientBootstrap] Loading systems...");

        this.setCurrentStepInformation(StepInformation.LOADING_DISCORD_INTEGRATION.getText().getString());
        this.clientManager.getRpcManager().startRPC(Minecraft.getInstance());

        this.setCurrentStepInformation(StepInformation.LOADING_VIDEO_SYSTEMS.getText().getString());
        this.clientManager.getVideoManager().init();
    }

    public void finishResourceLoading() {
        if (this.isClientResourceLoadingFinished()) return;
        this.clientResourceLoadingFinished = true;

        SkyblockMod.LOGGER.info(String.format("[SummumNetwork] Client started in %sms, made with <3 and have fun !", Duration.between(SkyblockMod.getStartTime(), Instant.now()).toMillis()));

        Minecraft.getInstance().displayGuiScreen(new MainMenuVideoContainer());
    }

    private void loadClient() {
        this.clientManager.getGameplayManager().init();
    }

    public boolean isClientInitialized() {
        return isClientInitialized;
    }

    public void setClientInitialized(boolean clientInitialized) {
        isClientInitialized = clientInitialized;
    }

    public Step getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStepInformation(String currentStepInformation) {
        this.currentStepInformation = currentStepInformation;
    }

    public String getCurrentStepInformation() {
        return currentStepInformation;
    }

    public void setCurrentStep(Step currentStep) {
        this.currentStep = currentStep;
    }

    public boolean isClientResourceLoadingFinished() {
        return clientResourceLoadingFinished;
    }

    public void setClientResourceLoadingFinished(boolean clientResourceLoadingFinished) {
        this.clientResourceLoadingFinished = clientResourceLoadingFinished;
    }

    public enum Step {
        PREPARE(new TranslationTextComponent("client.bootstrap.preparing")),
        LOADING_SYSTEMS(new TranslationTextComponent("client.bootstrap.loading_systems")),
        LOADING_CLIENT(new TranslationTextComponent("client.bootstrap.loading_client")),
        RELOADING_RESOURCES(new TranslationTextComponent("client.bootstrap.reloading_resources"))
        ;

        private final ITextComponent text;

        Step(ITextComponent text) {
            this.text = text;
        }

        public ITextComponent getText() {
            return text;
        }
    }

    public enum StepInformation {
        LOADING_FONTS(new TranslationTextComponent("client.bootstrap.loading_fonts")),
        COMPILING_SHADERS(new TranslationTextComponent("client.bootstrap.compiling_shaders")),
        LOADING_DISCORD_INTEGRATION(new TranslationTextComponent("client.bootstrap.loading_discord_integration")),
        LOADING_VIDEO_SYSTEMS(new TranslationTextComponent("client.bootstrap.loading_video_systems"))
        ;

        private final ITextComponent text;

        StepInformation(ITextComponent text) {
            this.text = text;
        }

        public ITextComponent getText() {
            return text;
        }
    }
}
