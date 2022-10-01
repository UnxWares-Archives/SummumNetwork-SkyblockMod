package fr.summumnetwork.skyblockmod.common.blocks;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;

import java.util.Objects;

public class CrateBlock extends Block {

    public CrateBlock() {
        super(AbstractBlock.Properties.of(Material.STONE).strength(-1.0F, 3600000.0F).noDrops());
    }

    @Override
    public boolean hasTileEntity(BlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(BlockState state, IBlockReader world) {
        return new CrateTile();
    }

    @Override
    public ActionResultType use(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockRayTraceResult p_225533_6_) {

        if ((world.getBlockEntity(pos) instanceof CrateTile)) {
            CrateTile tile = (CrateTile) world.getBlockEntity(pos);
            ItemStack stack = player.getItemInHand(hand);

            Objects.requireNonNull(tile).openCrate(tile, stack, player, player.isShiftKeyDown());

            return ActionResultType.SUCCESS;
        }

        return ActionResultType.PASS;
    }


}
