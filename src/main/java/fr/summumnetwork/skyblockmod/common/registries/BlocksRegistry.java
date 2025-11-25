package fr.summumnetwork.skyblockmod.common.registries;

import fr.summumnetwork.skyblockmod.SkyblockConstants;
import fr.summumnetwork.skyblockmod.common.blocks.SoundRemoverBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public class BlocksRegistry {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, SkyblockConstants.MOD_ID);


    public static final RegistryObject<Block> SOUND_REMOVER_BLOCK = createBlock("sound_remover_block", SoundRemoverBlock::new);

    public static RegistryObject<Block> createBlock(String name, Supplier<? extends Block> supplier) {
        RegistryObject<Block> block = BLOCKS.register(name, supplier);
        ItemsRegistry.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().tab(GroupsRegistry.BLOCKS_TAB)));
        return block;
    }
}
