package fr.summumnetwork.skyblockmod.core.registries;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.tiles.SoundRemoverTile;
import net.minecraft.tileentity.TileEntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class TileEntitiesRegistry {

    public static final DeferredRegister<TileEntityType<?>> TILES = DeferredRegister.create(ForgeRegistries.TILE_ENTITIES, SkyblockMod.MOD_ID);

    public static final RegistryObject<TileEntityType<?>> SOUND_REMOVER_TILE = TILES.register("sound_remover_tile", () -> TileEntityType.Builder.create(SoundRemoverTile::new, BlocksRegistry.SOUND_REMOVER_BLOCK.get()).build(null));
}
