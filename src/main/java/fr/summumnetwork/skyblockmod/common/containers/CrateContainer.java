package fr.summumnetwork.skyblockmod.common.containers;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import fr.summumnetwork.skyblockmod.core.init.ModContainers;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CrateContainer extends Container {

    private TileEntity tile;

    private String loots;

    public CrateContainer(int windowId, PlayerInventory playerInventory, World world, BlockPos pos) {
        super(ModContainers.CRATE.get(), windowId);

        this.tile =  world.getBlockEntity(pos);

        CrateTile crateTile = (CrateTile) this.tile;

        this.loots = crateTile.getName();


        SkyblockMod.LOGGER.info("SSA " + this.getLoots());
    }

    @Override
    public boolean stillValid(PlayerEntity p_75145_1_) {
        return true;
    }

    public TileEntity getTile() {
        return tile;
    }

    public String getLoots() {
        return loots;
    }

    public static class Provider implements INamedContainerProvider {

        private BlockPos pos;

        public Provider(BlockPos containerPos) {
            this.pos = containerPos;
        }

        @Override
        public ITextComponent getDisplayName() {
            return new TranslationTextComponent("container.crate");
        }

        @Nullable
        @Override
        public Container createMenu(int p_createMenu_1_, PlayerInventory p_createMenu_2_, PlayerEntity p_createMenu_3_) {
            return new CrateContainer(p_createMenu_1_, p_createMenu_2_, p_createMenu_3_.level, pos);
        }
    }
}
