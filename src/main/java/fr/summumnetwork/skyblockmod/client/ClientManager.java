package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.debug.ClientDebugManager;
import fr.summumnetwork.skyblockmod.client.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.client.keybindings.KeybindingRegistry;
import fr.summumnetwork.skyblockmod.client.rendering.font.FontManager;
import fr.summumnetwork.skyblockmod.client.rendering.screen.ConvertScreen;
import fr.summumnetwork.skyblockmod.core.registries.ContainersRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScreenManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;


/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

@OnlyIn(Dist.CLIENT)
public class ClientManager {

    private final ClientLoader clientLoader = new ClientLoader(this);
    private final RPCManager rpcManager = new RPCManager();
    private final KamiModulesManager kamiModulesManager = new KamiModulesManager();
    private final ClientDebugManager clientDebugManager = new ClientDebugManager();
    private FontManager fontManager;

    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);

        /*Add Client Initialisation Stages*/
        this.clientLoader.addInitialisationStage(ClientInitialisationStage.LOAD_DISCORD_INTEGRATION, () -> this.rpcManager.startRPC(Minecraft.getInstance()));
        if (SkyblockMod.DEBUG_MODE) this.clientLoader.addInitialisationStage(ClientInitialisationStage.LOAD_DEBUG_FEATURES, this.clientDebugManager::loadDebugManager);
        this.clientLoader.addInitialisationStage(ClientInitialisationStage.LOAD_KAMI_MODULES, this.kamiModulesManager::loadModules);
        this.clientLoader.addInitialisationStage(ClientInitialisationStage.LOAD_GAMEPLAY_MODULES, () -> SkyblockMod.getAizenModuleLoader().loadClientModules());
        this.clientLoader.addInitialisationStage(ClientInitialisationStage.LOAD_ASSETS, () -> SkyblockMod.LOGGER.info("Loading assets"));
    }

    private void clientSetup(FMLClientSetupEvent e) {
        ScreenManager.register(ContainersRegistry.CONVERT.get(), ConvertScreen::new);
        KeybindingRegistry.registerKeybindings();
    }

    public ClientLoader getClientLoader() {
        return clientLoader;
    }

    public void setFontManager(FontManager fontManager) {
        this.fontManager = fontManager;
    }

    public FontManager getFontManager() {
        return this.fontManager;
    }

    public KamiModulesManager getKamiModulesManager() {
        return kamiModulesManager;
    }

    public ClientDebugManager getClientDebugManager() {
        return clientDebugManager;
    }
}
