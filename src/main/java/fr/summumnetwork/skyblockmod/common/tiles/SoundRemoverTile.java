package fr.summumnetwork.skyblockmod.common.tiles;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.blocks.sound_remover.SoundRemoverManager;
import fr.summumnetwork.skyblockmod.common.items.SoundRemoverUpgradeItem;
import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import fr.summumnetwork.skyblockmod.core.registries.TileEntitiesRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SUpdateTileEntityPacket;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SoundRemoverTile extends TileEntity {

    private SoundRemoverType soundRemoverType;

    public SoundRemoverTile() {
        super(TileEntitiesRegistry.SOUND_REMOVER_TILE.get());
        setSoundRemoverTier(SoundRemoverType.TIER1);
    }

    @Override
    public void read(BlockState state, CompoundNBT nbt) {
        super.read(state, nbt);

        for (SoundRemoverType type : SoundRemoverType.values()) {

            if (type.getId().equals(nbt.getString("soundRemoverType"))) soundRemoverType = type;
        }

    }

    @NotNull
    @Override
    public CompoundNBT write(CompoundNBT nbt) {
        super.write(nbt);

        nbt.putString("soundRemoverType", soundRemoverType.getId());

        return nbt;
    }

    public void setSoundRemoverTier(SoundRemoverType soundRemoverType) {
        this.soundRemoverType = soundRemoverType;
    }

    public void openSoundRemover(SoundRemoverTile tile, PlayerEntity player, World world) {
        SkyblockMod.LOGGER.info("OPENED " + tile.getSoundRemoverType() + " " + player.getName().getString());
        if (player.getHeldItem(Hand.MAIN_HAND).getItem() instanceof SoundRemoverUpgradeItem && this.getSoundRemoverType().equals(SoundRemoverType.TIER4)){
            if (!world.isRemote) {
                switch (this.getSoundRemoverType()) {
                    case TIER4:
                        break;
                    case TIER1:
                        player.inventory.decrStackSize(player.inventory.currentItem, 1);
                        this.setSoundRemoverTier(SoundRemoverType.TIER2);
                        break;
                    case TIER2:
                        player.inventory.decrStackSize(player.inventory.currentItem, 1);
                        this.setSoundRemoverTier(SoundRemoverType.TIER3);
                        break;
                    case TIER3:
                        player.inventory.decrStackSize(player.inventory.currentItem, 1);
                        this.setSoundRemoverTier(SoundRemoverType.TIER4);
                        break;
                }
                this.updateNBT(world);
            }
            return;
        }
        if (!world.isRemote){
            this.updateNBT(world);
        }
        if (world.isRemote) {
            final SoundRemoverManager soundRemoverManager = SkyblockMod.getClientManager().getGameplayManager().getSoundRemoverManager();
            soundRemoverManager.showMainMenu();
        }
    }

    public SoundRemoverType getSoundRemoverType() {
        return soundRemoverType;
    }

    @Nullable
    @Override
    public SUpdateTileEntityPacket getUpdatePacket() {
        CompoundNBT nbt = new CompoundNBT();
        this.write(nbt);
        return new SUpdateTileEntityPacket(this.getPos(), 1, nbt);
    }

    @Override
    public void onDataPacket(NetworkManager net, SUpdateTileEntityPacket pkt) {
        CompoundNBT nbt = pkt.getNbtCompound();
        this.read(this.getBlockState(), nbt);
    }

    public void updateNBT(World world){
        if (!world.isRemote) world.notifyBlockUpdate(this.getPos(), this.getBlockState(), this.getBlockState(), 2);
    }
}
