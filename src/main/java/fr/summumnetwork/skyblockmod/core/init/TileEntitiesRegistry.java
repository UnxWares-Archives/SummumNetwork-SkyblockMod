package fr.summumnetwork.skyblockmod.core.init;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import net.minecraft.tileentity.TileEntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class TileEntitiesRegistry {

    public static final DeferredRegister<TileEntityType<?>> TILES = DeferredRegister.create(ForgeRegistries.TILE_ENTITIES, SkyblockMod.MOD_ID);

    public static final RegistryObject<TileEntityType<?>> CRATE_TILE = TILES.register("crate_tile", () -> TileEntityType.Builder.of(CrateTile::new, BlocksRegistry.CRATE_BLOCK.get()).build(null));
}
