package fr.summumnetwork.skyblockmod.common.tiles;

import fr.summumnetwork.skyblockmod.common.items.SoundRemoverUpgradeItem;
import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import fr.summumnetwork.skyblockmod.core.network.data.SoundRemoverMainPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.server.SSoundRemoverMainPlayPacket;
import fr.summumnetwork.skyblockmod.core.registries.TileEntitiesRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.network.play.server.SUpdateTileEntityPacket;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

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

            if (type.getId().equals(nbt.getInt("soundRemoverType"))) soundRemoverType = type;
        }

    }

    @NotNull
    @Override
    public CompoundNBT write(CompoundNBT nbt) {
        super.write(nbt);

        nbt.putInt("soundRemoverType", soundRemoverType.getId());

        return nbt;
    }

    public void setSoundRemoverTier(SoundRemoverType soundRemoverType) {
        this.soundRemoverType = soundRemoverType;
    }

    public void openSoundRemover(SoundRemoverTile tile, PlayerEntity player, World world) {
        if (world.isRemote) return;
        if (player.getHeldItem(Hand.MAIN_HAND).getItem() instanceof SoundRemoverUpgradeItem && !this.getSoundRemoverType().equals(SoundRemoverType.TIER4)){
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
            return;
        }
        new SSoundRemoverMainPlayPacket(new SoundRemoverMainPacketData(this.getSoundRemoverType())).sendToClient((ServerPlayerEntity) player);
    }

    public SoundRemoverType getSoundRemoverType() {
        return soundRemoverType;
    }

}
