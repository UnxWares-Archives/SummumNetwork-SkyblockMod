package fr.summumnetwork.skyblockmod.server.events;

import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.enums.BlockedInteractionsItems;
import fr.summumnetwork.skyblockmod.server.enums.BlockedItems;
import fr.summumnetwork.skyblockmod.server.gameplay.commands.CommandManager;
import fr.summumnetwork.skyblockmod.server.gameplay.farm.FarmManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Map;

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
    public static void onBlockBreak(final BlockEvent.BreakEvent e) {
        PlayerEntity player = e.getPlayer();

        switch (player.level.toString()) {
            case "ServerLevel[farm]":
                FarmManager.blockBreak(e);
                break;
        }
    }

    @SubscribeEvent
    public static void onPlayerInteract(final PlayerInteractEvent e) {
        BlockedInteractionsItems.BlockedInteractionsItemsHandler.handlePlayerInteractions(e);
    }

    @SubscribeEvent
    public static void onAttackEntity(final AttackEntityEvent e) {
        //TODO MOVE LATER
        if (!(e.getTarget() instanceof PlayerEntity)) return;
        if (!e.getPlayer().level.toString().equals("ServerLevel[arena]")) return;
        e.setCanceled(true);
        PlayerUtils.showInformationInChat(e.getPlayer(), ServerResponses.DONT_PVP_HERE.getMessage());
    }

    @SubscribeEvent
    public static void onLivingFall(final LivingFallEvent e) {
        //TODO MOVE LATER
        if (!(e.getEntity() instanceof PlayerEntity)) return;
        if (e.getEntity().level.toString().equals("ServerLevel[arena]")) return;

        e.setCanceled(true);
    }

    @SubscribeEvent
    public static void onPlayerJoin(final PlayerEvent.PlayerLoggedInEvent e) {
        PlayerConnectionHandler.handlePlayerConnection(e);
    }

    @SubscribeEvent
    public static void onPlayerQuit(final PlayerEvent.PlayerLoggedOutEvent e) {
        PlayerConnectionHandler.handlePlayerDisconnection(e);
    }

    @SubscribeEvent
    public static void onCommandRegister(RegisterCommandsEvent e) {
        CommandManager.registerCommands(e.getDispatcher());
    }

    private static Map<ServerPlayerEntity, Integer> time = Maps.newHashMap();
    @SubscribeEvent
    public static void playerMove(PlayerMoveEvent event) {
        if (!time.containsKey(event.getPlayer())) {
            time.put(event.getPlayer(), 0);
            return;
        }
        if (time.get(event.getPlayer()) != 0) {
            time.replace(event.getPlayer(), 0);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) return;

    }
}
