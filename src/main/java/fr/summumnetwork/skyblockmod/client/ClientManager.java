package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.debug.ClientDebugManager;
import fr.summumnetwork.skyblockmod.client.gameplay.GameplayManager;
import fr.summumnetwork.skyblockmod.client.gameplay.keybindings.KeybindingRegistry;
import fr.summumnetwork.skyblockmod.client.ui.font.FontManager;
import fr.summumnetwork.skyblockmod.client.ui.screen.ConvertScreen;
import fr.summumnetwork.skyblockmod.client.ui.shaders.ShaderManager;
import fr.summumnetwork.skyblockmod.core.registries.ArgumentsRegistry;
import fr.summumnetwork.skyblockmod.core.registries.ContainersRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@OnlyIn(Dist.CLIENT)
public class ClientManager {

    private final ClientLoader clientLoader = new ClientLoader(this);
    private final RPCManager rpcManager = new RPCManager();
    private final ShaderManager shaderManager = new ShaderManager();
    private final GameplayManager gameplayManager = new GameplayManager();
    private final ClientDebugManager clientDebugManager = new ClientDebugManager();
    private FontManager fontManager;

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        /*Add Client Initialisation Stages*/
        this.clientLoader.addInitialisationStage(ClientLoader.ClientInitialisationStage.LOAD_DISCORD_INTEGRATION, () -> this.rpcManager.startRPC(Minecraft.getInstance()));
        this.clientLoader.addInitialisationStage(ClientLoader.ClientInitialisationStage.COMPILE_SHADERS, this.shaderManager::init);
        this.clientLoader.addInitialisationStage(ClientLoader.ClientInitialisationStage.LOAD_GAMEPLAY_MODULES, this.gameplayManager::init);
        if (SkyblockMod.DEBUG_MODE)
            this.clientLoader.addInitialisationStage(ClientLoader.ClientInitialisationStage.LOAD_DEBUG_FEATURES, this.clientDebugManager::loadDebugManager);
        this.clientLoader.addInitialisationStage(ClientLoader.ClientInitialisationStage.LOAD_ASSETS, () -> SkyblockMod.LOGGER.info("Loading assets"));
    }

    private void clientSetup(FMLClientSetupEvent e) {
        ScreenManager.register(ContainersRegistry.CONVERT.get(), ConvertScreen::new);
        KeybindingRegistry.registerKeybindings();
        ArgumentsRegistry.register();
    }

    public ClientLoader getClientLoader() {
        return clientLoader;
    }

    public GameplayManager getGameplayManager() {
        return gameplayManager;
    }

    public void setFontManager(FontManager fontManager) {
        this.fontManager = fontManager;
    }

    public FontManager getFontManager() {
        return this.fontManager;
    }

    public ClientDebugManager getClientDebugManager() {
        return clientDebugManager;
    }
}
