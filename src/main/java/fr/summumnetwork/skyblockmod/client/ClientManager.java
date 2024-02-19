package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.gameplay.keybindings.KeybindingRegistry;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.media.VideoManager;
import fr.summumnetwork.skyblockmod.client.ui.screen.ConvertScreen;
import fr.summumnetwork.skyblockmod.client.ui.shaders.ShaderManager;
import fr.summumnetwork.skyblockmod.core.registries.ArgumentsRegistry;
import fr.summumnetwork.skyblockmod.core.registries.ContainersRegistry;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.Objects;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@OnlyIn(Dist.CLIENT)
public class ClientManager {

    //private final OldClientLoader oldClientLoader = new OldClientLoader(this);
    private final ClientBootstrap clientBootstrap = new ClientBootstrap(this);
    private final ShaderManager shaderManager = new ShaderManager(this);
    private final RPCManager rpcManager = new RPCManager();
    private final VideoManager videoManager = new VideoManager();
    private final GameplayManager gameplayManager = new GameplayManager();
    private FontManager fontManager;

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        this.clientBootstrap.init();

        /*Add Client Initialisation Stages*/
        /*this.oldClientLoader.addInitialisationStage(OldClientLoader.ClientInitialisationStage.LOAD_DISCORD_INTEGRATION, () -> this.rpcManager.startRPC(Minecraft.getInstance()));
        this.oldClientLoader.addInitialisationStage(OldClientLoader.ClientInitialisationStage.COMPILE_SHADERS, this.shaderManager::init);
        this.oldClientLoader.addInitialisationStage(OldClientLoader.ClientInitialisationStage.LOAD_GAMEPLAY_MODULES, this.gameplayManager::init);
        if (SkyblockMod.DEBUG_MODE)
            this.oldClientLoader.addInitialisationStage(OldClientLoader.ClientInitialisationStage.LOAD_DEBUG_FEATURES, this.clientDebugManager::loadDebugManager);
        this.oldClientLoader.addInitialisationStage(OldClientLoader.ClientInitialisationStage.LOAD_ASSETS, () -> SkyblockMod.LOGGER.info("Loading assets"));*/
    }

    private void clientSetup(FMLClientSetupEvent e) {
        ScreenManager.registerFactory(ContainersRegistry.CONVERT.get(), ConvertScreen::new);
        KeybindingRegistry.registerKeybindings();
        ArgumentsRegistry.register();
    }

    public void loadFontManager() {
        System.out.println("Loading font manager");
        this.fontManager = new FontManager("Inter.ttf", 128, FontManager.Lang.FR, true, 0.0f, 10.0f, 0.0f, 30.0f);
    }

    public ClientBootstrap getClientBootstrap() {
        return clientBootstrap;
    }

    public ShaderManager getShaderManager() {
        return shaderManager;
    }

    public RPCManager getRpcManager() {
        return rpcManager;
    }

    public VideoManager getVideoManager() {
        return videoManager;
    }

    public GameplayManager getGameplayManager() {
        return gameplayManager;
    }

    public FontManager getFontManager() {
        return this.fontManager;
    }
}
