package fr.summumnetwork.skyblockmod.core.init;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.groups.ModGroups;
import fr.summumnetwork.skyblockmod.common.items.CoinItem;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import net.minecraft.item.Item;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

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

public class ItemsRegistry {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, SkyblockMod.MOD_ID);

    public static final RegistryObject<Item> COIN = ITEMS.register("coin", () -> new CoinItem(new Item.Properties().tab(ModGroups.ITEMS_TAB)));
    public static final RegistryObject<Item> CRATE_KEY = ITEMS.register("crate_key", () -> new CrateKeyItem(new Item.Properties().tab(ModGroups.ITEMS_TAB)));

}
