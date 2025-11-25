package fr.summumnetwork.skyblockmod.server;

import fr.summumnetwork.basemod.lib.abstracts.AbstractServerProxy;
import fr.summumnetwork.skyblockmod.server.gameplay.areas.AreaManager;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.server.ServerLifecycleHooks;

public class ServerProxy extends AbstractServerProxy {

    @Override
    public void init() {

    }

    public static MinecraftServer getServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }
}
