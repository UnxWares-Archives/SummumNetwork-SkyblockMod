package fr.summumnetwork.skyblockmod.client.ui.shaders;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ClientBootstrap;
import fr.summumnetwork.skyblockmod.client.ClientManager;

import java.time.Duration;
import java.time.Instant;
import java.util.stream.Stream;

public class ShaderManager {

    private final ClientManager clientManager;

    private int shadersSize;
    private int compiledShaders;

    public ShaderManager(ClientManager clientManager) {
        this.clientManager = clientManager;
    }

    public void init() {
        SkyblockMod.LOGGER.info("[ShaderManager] Initializing ShaderManager !");
        this.shadersSize = ShadersRegistry.values().length;

        SkyblockMod.LOGGER.info(String.format("[ShaderManager] Compiling %s shaders", this.shadersSize));
        final Instant startTime = Instant.now();

        Stream.of(ShadersRegistry.values()).forEach(shader -> {
            this.compiledShaders++;
            shader.getShader().compile();
            this.clientManager.getClientBootstrap().setCurrentStepInformation(String.format("%s (%s/%s)", ClientBootstrap.StepInformation.COMPILING_SHADERS.getText().getString(), this.compiledShaders, this.shadersSize));
           /* SkyblockMod.getClientManager().getClientLoader().setCustomStageMessage(
                    SkyblockMod.getClientManager().getClientLoader().getCurrentInitialisationStage().getMessage() + String.format(" (%s/%s)", this.compiledShaders, this.shadersSize));*/
            SkyblockMod.LOGGER.info(String.format("[ShaderManager] Compiled %s/%s shaders", this.compiledShaders, this.shadersSize));
        });
        SkyblockMod.LOGGER.info(String.format("[ShaderManager] Compiled %s shaders in %sms", this.compiledShaders, Duration.between(startTime, Instant.now()).toMillis()));
        SkyblockMod.LOGGER.info("[ShaderManager] Creating shaders effects");

        Stream.of(ShadersEffects.values()).forEach(ShadersEffects::load);
    }
}
