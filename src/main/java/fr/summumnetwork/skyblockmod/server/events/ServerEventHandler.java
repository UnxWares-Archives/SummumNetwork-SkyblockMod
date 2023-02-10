package fr.summumnetwork.skyblockmod.server.events;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.core.utils.PlayerUtils;
import fr.summumnetwork.skyblockmod.core.utils.ServerResponses;
import fr.summumnetwork.skyblockmod.server.database.ip.IpDatabase;
import fr.summumnetwork.skyblockmod.server.enums.BlockedInteractionsItems;
import fr.summumnetwork.skyblockmod.server.enums.BlockedItems;
import fr.summumnetwork.skyblockmod.server.farm.FarmManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerList;
import net.minecraft.util.Hand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.Objects;

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.DEDICATED_SERVER)
public class ServerEventHandler {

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
    public static void onPlayerTick(final TickEvent.PlayerTickEvent e) {
        BlockedItems.BlockedItemsHandler.handlePlayerTick(e);
    }

    @SubscribeEvent
    public static void onAttackEntity(final AttackEntityEvent e) {
        //TODO MOVE LATER
        if (!(e.getTarget() instanceof PlayerEntity)) return;
        if (!e.getPlayer().level.toString().equals("ServerLevel[arena]")) return;
        e.setCanceled(true);
        PlayerUtils.showInformation(e.getPlayer(), ServerResponses.DONT_PVP_HERE.getMessage());
    }

    @SubscribeEvent
    public static void onLivingFall(final LivingFallEvent e) {
        //TODO MOVE LATER
        if (!(e.getEntity() instanceof PlayerEntity)) return;
        if (e.getEntity().level.toString().equals("ServerLevel[arena]")) return;

        e.setCanceled(true);
    }

    @SubscribeEvent
    public static void playerJoin(final PlayerEvent.PlayerLoggedInEvent e){
        PlayerConnectionHandler.handlePlayerConnection(e);
    }
    @SubscribeEvent
    public static void playerQuit(final PlayerEvent.PlayerLoggedOutEvent e) {
        PlayerConnectionHandler.handlePlayerDisconnection(e);
    }
}
