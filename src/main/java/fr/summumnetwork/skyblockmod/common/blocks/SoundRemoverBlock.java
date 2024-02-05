package fr.summumnetwork.skyblockmod.common.blocks;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import fr.summumnetwork.skyblockmod.common.tiles.SoundRemoverTile;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootContext;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SoundRemoverBlock extends Block {

    public SoundRemoverBlock() {
        super(Properties.of(Material.WOOD).strength(2.0F, 2.0F));
    }

    @Override
    public boolean hasTileEntity(BlockState state) {
        return true;
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootContext.Builder builder) {
        List<ItemStack> drops = new ArrayList<>();
        drops.add(new ItemStack(this));
        return drops;
    }

    @Override
    public TileEntity createTileEntity(BlockState state, IBlockReader world) {
        return new SoundRemoverTile();
    }

    @Override
    public ActionResultType use(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockRayTraceResult p_225533_6_) {

        if ((world.getBlockEntity(pos) instanceof SoundRemoverTile)) {
            SoundRemoverTile tile = (SoundRemoverTile) world.getBlockEntity(pos);

            Objects.requireNonNull(tile).openSoundRemover(tile,player);

            return ActionResultType.SUCCESS;
        }

        return ActionResultType.PASS;
    }


}
