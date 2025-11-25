package fr.summumnetwork.skyblockmod.common.registries;

import fr.summumnetwork.basemod.Constants;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import fr.summumnetwork.skyblockmod.common.items.SoundRemoverUpgradeItem;
import net.minecraft.item.Item;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class ItemsRegistry {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Constants.MOD_ID);

    public static final RegistryObject<Item> SOUND_REMOVER_UPGRADE = ITEMS.register("sound_remover_upgrade", () -> new SoundRemoverUpgradeItem(new Item.Properties().tab(GroupsRegistry.ITEMS_TAB)));
    public static final RegistryObject<Item> CRATE_KEY = ITEMS.register("crate_key", () -> new CrateKeyItem(new Item.Properties().tab(GroupsRegistry.ITEMS_TAB)));

}
