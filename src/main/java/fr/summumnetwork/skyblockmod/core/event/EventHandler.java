package fr.summumnetwork.skyblockmod.core.event;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.commands.FurnaceCommand;
import fr.summumnetwork.skyblockmod.common.commands.TestCommand;
import fr.summumnetwork.skyblockmod.core.utils.MessageText;
import fr.summumnetwork.skyblockmod.core.utils.MessageUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.command.ConfigCommand;

/**
 *
 * SummumSkyblock Mod
 *
 * @author SummumNetwork Team
 * @version 1.0
 * @since 02-03-2022
 * @link https://www.summum-network.net
 *
 * SummumNetwork© All right Reserved
 *
 **/

@Mod.EventBusSubscriber(modid = SkyblockMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EventHandler {

    @SubscribeEvent
    public static void onPlayerInteract(final PlayerInteractEvent event) {
        PlayerEntity player = event.getPlayer();
        ItemStack itemStack = player.getItemInHand(Hand.MAIN_HAND).getStack();

        if (itemStack.getItem() == Items.ENDER_PEARL) {
            if (player.level.toString().contains("spawn-island")) {
                event.setCanceled(true);

                MessageUtil.send(player, MessageText.DONT_USE_HERE);
            } else if (player.level.toString().contains("Mine")) {
                event.setCanceled(true);

                MessageUtil.send(player, MessageText.DONT_USE_HERE);
            } else if (player.level.toString().contains("farm")) {
                event.setCanceled(true);

                MessageUtil.send(player, MessageText.DONT_USE_HERE);
            } else if (player.level.toString().contains("tuto")) {
                event.setCanceled(true);

                MessageUtil.send(player, MessageText.DONT_USE_HERE);
            } else if (player.level.toString().contains("event")) {
                event.setCanceled(true);

                MessageUtil.send(player, MessageText.DONT_USE_HERE);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerContainerOpen(final TickEvent.PlayerTickEvent event) {

        PlayerInventory currentInventory = event.player.inventory;

        for (int i = 0; i < currentInventory.getContainerSize(); i++) {
            ItemStack itemStack = currentInventory.getItem(i).getStack();

            if (itemStack.getItem() == Items.BEDROCK) {
                MessageUtil.send(event.player, MessageText.DONT_HAVE_ITEM);
                currentInventory.removeItem(itemStack);
//            }// else if (itemStack.getItem() == CustomBlocks.carpenty.asItem().getItem()) {
//                MessageUtil.send(event.player, MessageText.DONT_HAVE_ITEM);
//                currentInventory.removeItem(itemStack);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerPvp(final AttackEntityEvent e) {

        if (e.getTarget() instanceof PlayerEntity) {
            if (!e.getPlayer().level.toString().contains("pvp-arena")) {
                MessageUtil.send(e.getPlayer(), MessageText.DONT_PVP_HERE);

                e.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerFallDamage(final LivingFallEvent e) {

        if (e.getEntity() instanceof PlayerEntity) {
            if (e.getEntity().level.toString().contains("spawn-island")) {
                e.setCanceled(true);
            } else if (e.getEntity().level.toString().contains("event")) {
                e.setCanceled(true);
            } else if (e.getEntity().level.toString().contains("farm")) {
                e.setCanceled(true);
            } else if (e.getEntity().level.toString().contains("Mine")) {
                e.setCanceled(true);
            } else if (e.getEntity().level.toString().contains("tuto")) {
                e.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onCommandRegister(RegisterCommandsEvent e) {
        new FurnaceCommand(e.getDispatcher());
        new TestCommand(e.getDispatcher());

        ConfigCommand.register(e.getDispatcher());
    }
}
