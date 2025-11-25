package fr.summumnetwork.skyblockmod.client;

import fr.summumnetwork.basemod.lib.abstracts.AbstractClientProxy;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.Sound;
import net.minecraft.client.gui.screen.ConnectingScreen;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.multiplayer.ServerData;

import java.util.ArrayList;
import java.util.List;

public class ClientProxy extends AbstractClientProxy {

    private static ClientProxy instance;

    private ConnectingScreen connectingScreen;
    public List<Sound> sounds = new ArrayList<>();

    @Override
    public void init() {
        instance = this;
    }

    public void joinServer() {
        this.joinServer(new ServerData("SummumNetwork", "localhost", false));
    }

    public void joinServer(ServerData data) {
        this.connectingScreen = new ConnectingScreen(new MainMenuScreen(), Minecraft.getInstance(), data);

        Minecraft.getInstance().setScreen(this.connectingScreen);
    }

    public static ClientProxy getInstance() {
        return instance;
    }
}
