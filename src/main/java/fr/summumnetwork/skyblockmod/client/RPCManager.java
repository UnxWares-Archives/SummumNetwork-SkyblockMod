package fr.summumnetwork.skyblockmod.client;

import club.minnced.discord.rpc.DiscordEventHandlers;
import club.minnced.discord.rpc.DiscordRPC;
import club.minnced.discord.rpc.DiscordRichPresence;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class RPCManager {

    private final DiscordRPC rpcLib = DiscordRPC.INSTANCE;
    private final DiscordEventHandlers handlers = new DiscordEventHandlers();
    private final DiscordRichPresence RPC = new DiscordRichPresence();
    private boolean isStarted;

    private void makeChanges(RPCCallback callback) {
        if (this.isStarted) callback.updateRPC(this.RPC);
    }

    void startRPC(Minecraft mc) {
        if (this.isStarted) return;
        SkyblockMod.LOGGER.info("Starting RPC");

        final String applicationID = "1041389596837150760";

        this.handlers.ready = (user) -> SkyblockMod.LOGGER.info(String.format("Discord RPC loaded for %s#%s", user.username, user.discriminator));
        this.rpcLib.Discord_Initialize(applicationID, this.handlers, true, "");

        this.RPC.startTimestamp = System.currentTimeMillis() / 1000;
        this.RPC.largeImageText = "SummumNetwork";
        this.RPC.largeImageKey = "summumnetwork";
        this.RPC.details = "Chargement du jeu";
        this.RPC.smallImageKey = "summumnetwork";
        this.RPC.smallImageText = mc.getSession().getUsername();
        this.rpcLib.Discord_UpdatePresence(this.RPC);
        this.isStarted = true;


        new Thread(() -> {
            while (!Thread.currentThread().isInterrupted() && mc.isRunning() && this.isStarted) {
                try {
                    if (SkyblockMod.DEBUG_MODE) {
                        this.makeChanges(rpc -> {
                            rpc.details = "Development in progress...";

                        });
                        return;
                    }

                    if (mc.currentScreen instanceof MainMenuScreen) {
                        this.makeChanges(rpc -> {
                            rpc.details = "Dans le menu principal";
                        });
                    }
                    this.rpcLib.Discord_UpdatePresence(RPC);
                    this.rpcLib.Discord_RunCallbacks();
                    Thread.sleep(2000);
                } catch (InterruptedException e) { }
            }
            this.rpcLib.Discord_Shutdown();
            this.isStarted = false;
        }, "SummumRPC-Handler").start();
    }

    @FunctionalInterface
    public interface RPCCallback {
        void updateRPC(DiscordRichPresence rpc);
    }
}
