package fr.summumnetwork.skyblockmod.common.registries;

import fr.summumnetwork.skyblockmod.SkyblockConstants;
import fr.summumnetwork.skyblockmod.common.tiles.SoundRemoverTile;
import net.minecraft.tileentity.TileEntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class TileEntitiesRegistry {

    public static final DeferredRegister<TileEntityType<?>> TILES = DeferredRegister.create(ForgeRegistries.TILE_ENTITIES, SkyblockConstants.MOD_ID);

    public static final RegistryObject<TileEntityType<?>> SOUND_REMOVER_TILE = TILES.register("sound_remover_tile", () -> TileEntityType.Builder.of(SoundRemoverTile::new, BlocksRegistry.SOUND_REMOVER_BLOCK.get()).build(null));
}
