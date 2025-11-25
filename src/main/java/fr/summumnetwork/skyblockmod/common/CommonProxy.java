package fr.summumnetwork.skyblockmod.common;

import fr.summumnetwork.basemod.common.network.NetworkManager;
import fr.summumnetwork.basemod.lib.abstracts.AbstractClientProxy;
import fr.summumnetwork.basemod.lib.abstracts.AbstractCommonProxy;
import fr.summumnetwork.basemod.lib.abstracts.AbstractServerProxy;
import fr.summumnetwork.skyblockmod.common.network.impl.client.CAreaDeletePlayPacket;
import fr.summumnetwork.skyblockmod.common.network.impl.client.CAreaUpdatePlayPacket;
import fr.summumnetwork.skyblockmod.common.network.impl.server.*;
import fr.summumnetwork.skyblockmod.common.registries.BlocksRegistry;
import fr.summumnetwork.skyblockmod.common.registries.ItemsRegistry;
import fr.summumnetwork.skyblockmod.common.registries.TileEntitiesRegistry;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public class CommonProxy extends AbstractCommonProxy {

    public CommonProxy(Class<? extends AbstractClientProxy> clientProxy, Class<? extends AbstractServerProxy> serverProxy) {
        super(clientProxy, serverProxy);
    }

    @Override
    public void init() {
        super.init();

        /* Register SkyblockMod Packets */
        NetworkManager.registerPacket(CAreaDeletePlayPacket.class);
        NetworkManager.registerPacket(CAreaUpdatePlayPacket.class);
        NetworkManager.registerPacket(SAbilitiesPacket.class);
        NetworkManager.registerPacket(SAreaDeletePlayPacket.class);
        NetworkManager.registerPacket(SAreaEnteringPlayPacket.class);
        NetworkManager.registerPacket(SAreaMenuPlayPacket.class);
        NetworkManager.registerPacket(SAreaRegisterPlayPacket.class);
        NetworkManager.registerPacket(SSoundRemoverMainPlayPacket.class);

        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        BlocksRegistry.BLOCKS.register(bus);
        ItemsRegistry.ITEMS.register(bus);
        TileEntitiesRegistry.TILES.register(bus);
    }
}
