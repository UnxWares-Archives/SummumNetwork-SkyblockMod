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
        PlayerEntity player = e.getPlayer();
        Item item = player.getItemInHand(Hand.MAIN_HAND).getItem();

        BlockedInteractionsItems.stream()
                .filter(i -> ForgeRegistries.ITEMS.getValue(new ResourceLocation(i.getItem())) == item)
                .forEach(i -> {
                    switch (i.getRegion()) {
                        case ALL:
                            e.setCanceled(true);
                            break;
                        case WITHOUT_IS:
                            if (player.level.toString().equals("ServerLevel[bskyblock_world]")) return;
                            if (player.level.toString().equals("ServerLevel[bskyblock_world_end]")) return;
                            if (player.level.toString().equals("ServerLevel[bskyblock_world_nether]")) return;
                            e.setCanceled(true);
                            break;
                        case WITHOUT_IS_ARENA:
                            if (player.level.toString().equals("ServerLevel[bskyblock_world]")) return;
                            if (player.level.toString().equals("ServerLevel[bskyblock_world_end]")) return;
                            if (player.level.toString().equals("ServerLevel[bskyblock_world_nether]")) return;
                            if (player.level.toString().equals("ServerLevel[arena]")) return;
                            e.setCanceled(true);
                            break;
                    }
                });
    }

    @SubscribeEvent
    public static void onPlayerTick(final TickEvent.PlayerTickEvent e) {
        PlayerInventory inventory = e.player.inventory;
        NonNullList<ItemStack> items = inventory.items;

        for (ItemStack stack : items) {
            Item item = stack.getItem();

            BlockedItems.stream()
                    .filter(i -> ForgeRegistries.ITEMS.getValue(new ResourceLocation(i.getItem())) == item)
                    .forEach(i -> {
                        inventory.removeItem(stack);
                    });
        }
    }

    @SubscribeEvent
    public static void onAttackEntity(final AttackEntityEvent e) {
        if (!(e.getTarget() instanceof PlayerEntity)) return;
        if (!e.getPlayer().level.toString().equals("ServerLevel[arena]")) return;
        e.setCanceled(true);
        PlayerUtils.showInformation(e.getPlayer(), ServerResponses.DONT_PVP_HERE.getMessage());
    }

    @SubscribeEvent
    public static void onLivingFall(final LivingFallEvent e) {
        if (!(e.getEntity() instanceof PlayerEntity)) return;
        if (e.getEntity().level.toString().equals("ServerLevel[arena]")) return;

        e.setCanceled(true);
    }

    @SubscribeEvent
    public static void playerJoin(final PlayerEvent.PlayerLoggedInEvent e){
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        MinecraftServer server = player.getServer();
        if (server == null) return;
        if (!IpDatabase.selectFromTable("pseudo", "ips").contains(player.getName().getString())){
            //Message de bienvenue
            //Création du truc dans autorisations
        }
        if (!IpDatabase.selectFromTablePerPlayer("ip","ips", player.getName().getString()).contains(player.getIpAddress())){
            IpDatabase.insert2ObjectInTable("ips", "pseudo", "ip", player.getName().getString(), player.getIpAddress());
        }
        PlayerList playerList = server.getPlayerList();
        for (PlayerEntity playerEntity : playerList.getPlayers()) {
            PlayerUtils.showInformation(playerEntity, player.getName().getString() + " vient de rejoindre le serveur");
        }
    }
    @SubscribeEvent
    public static void playerQuit(final PlayerEvent.PlayerLoggedOutEvent e) {
        ServerPlayerEntity player = (ServerPlayerEntity) e.getPlayer();
        MinecraftServer server = player.getServer();
        if (server == null) return;
        PlayerList playerList = server.getPlayerList();
        for (PlayerEntity playerEntity : playerList.getPlayers()) {
            PlayerUtils.showInformation(playerEntity, player.getName().getString() + " vient de quitter le serveur");
        }
    }
}
