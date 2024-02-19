package fr.summumnetwork.skyblockmod.server.utils;

import fr.summumnetwork.skyblockmod.server.ServerManager;
import net.minecraft.world.server.ServerWorld;

public class ServerUtils {

    public static ServerWorld getOverworld() {
        return ServerManager.getServer().func_241755_D_();
    }
}
