package fr.summumnetwork.skyblockmod.server.listeners;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.enums.BlockedInteractionsItems;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;
import fr.summumnetwork.skyblockmod.server.gameplay.farm.FarmManager;
import fr.summumnetwork.skyblockmod.server.gameplay.staff.StaffManager;
import fr.summumnetwork.skyblockmod.server.listeners.events.PlayerMoveEvent;
import fr.summumnetwork.skyblockmod.server.listeners.events.PlayerStayEvent;
import fr.summumnetwork.skyblockmod.server.listeners.handlers.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class ServerEventHandler {

    private static final StaffManager staffManager = SkyblockMod.getServerManager().getGameplayManager().getStaffManager();

    @SubscribeEvent
    public static void onLivingUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntity() instanceof ServerPlayerEntity) PlayerEntityEventHandler.onUpdate(event);
    }

    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent event) {
        ServerTickEventHandler.onServerTick(event);
    }

    @SubscribeEvent
    public static void onPlayerInteract(final PlayerInteractEvent event) {
        BlockedInteractionsItems.BlockedInteractionsItemsHandler.handlePlayerInteractions(event);
    }

    @SubscribeEvent
    public static void onPlayerJoin(final PlayerEvent.PlayerLoggedInEvent event) {
        final ServerPlayerEntity player = (ServerPlayerEntity) event.getPlayer();
        GameplayEventHandler.handleSyncConnection(player);
        StaffEventHandler.handlePlayerConnection(player);
        MessagesEventHandler.handlePlayerConnection(player);
        AFKEventHandler.handlePlayerAFKConnection(player);
        AreaEventHandler.sendAreasToPlayer(player);
    }

    @SubscribeEvent
    public static void onPlayerQuit(final PlayerEvent.PlayerLoggedOutEvent event) {
        final ServerPlayerEntity player = (ServerPlayerEntity) event.getPlayer();
        if (staffManager.getStaffModeEnablePlayers().contains(player)) {
            MessagesEventHandler.handlePlayerDisconnection(player);
        }
        AFKEventHandler.handlePlayerAFKDisconnection(player);
        StaffEventHandler.handleStaffDisconnection(player);
    }

    @SubscribeEvent
    public static void onCommandRegister(RegisterCommandsEvent event) {
        CommandManager.registerCommands(event.getDispatcher());
    }

    @SubscribeEvent
    public static void playerMove(PlayerMoveEvent event) {
        AFKEventHandler.handlePlayerAFKMove(event.getPlayer());
    }

    @SubscribeEvent
    public static void playerStay(PlayerStayEvent event) {
        AFKEventHandler.handlePlayerAFKStay(event.getPlayer());
    }

    @SubscribeEvent
    public static void onItemPickup(EntityItemPickupEvent event){
        if (event.getPlayer() instanceof ServerPlayerEntity) {
            StaffEventHandler.handleStaffPickupItem(event);
        }
    }
}
