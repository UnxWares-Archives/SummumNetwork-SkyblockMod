package fr.summumnetwork.skyblockmod.server.handlers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.network.NetworkManager;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.enums.BlockedInteractionsItems;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;
import fr.summumnetwork.skyblockmod.server.gameplay.farm.FarmManager;
import fr.summumnetwork.skyblockmod.server.handlers.events.PlayerMoveEvent;
import fr.summumnetwork.skyblockmod.server.handlers.events.PlayerStayEvent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.network.NetworkEvent;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class ServerEventHandler {

    @SubscribeEvent
    public static void onLivingUpdate(final LivingEvent.LivingUpdateEvent e) {
        if (e.getEntity() instanceof PlayerEntity) PlayerEntityEventHandler.onUpdate(e);
    }

    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent e) {
        ServerTickHandler.onServerTick(e);
    }

    @SubscribeEvent
    public static void onPlayerInteract(final PlayerInteractEvent e) {
        BlockedInteractionsItems.BlockedInteractionsItemsHandler.handlePlayerInteractions(e);
    }

    @SubscribeEvent
    public static void onPlayerJoin(final PlayerEvent.PlayerLoggedInEvent event) {
        PlayerConnectionHandler.handlePlayerConnection(event);
        AFKEventHandler.handlePlayerAFKConnection(event);
    }

    @SubscribeEvent
    public static void onPlayerQuit(final PlayerEvent.PlayerLoggedOutEvent event) {
        PlayerConnectionHandler.handlePlayerDisconnection(event);
        AFKEventHandler.handlePlayerAFKDisconnection(event);
    }

    @SubscribeEvent
    public static void onCommandRegister(RegisterCommandsEvent event) {
        CommandManager.registerCommands(event.getDispatcher());
    }

    @SubscribeEvent
    public static void playerMove(PlayerMoveEvent event) {
        AFKEventHandler.handlePlayerAFKMove(event);
    }

    @SubscribeEvent
    public static void playerStay(PlayerStayEvent event) {
        AFKEventHandler.handlePlayerAFKStay(event);
    }

}
