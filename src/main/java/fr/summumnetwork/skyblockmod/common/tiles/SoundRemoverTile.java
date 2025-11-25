package fr.summumnetwork.skyblockmod.common.tiles;

import fr.summumnetwork.skyblockmod.common.items.SoundRemoverUpgradeItem;
import fr.summumnetwork.skyblockmod.common.network.data.SoundRemoverMainPacketData;
import fr.summumnetwork.skyblockmod.common.network.impl.server.SSoundRemoverMainPlayPacket;
import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import fr.summumnetwork.skyblockmod.common.registries.TileEntitiesRegistry;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.nbt.CompoundNBT;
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
    public void load(BlockState state, CompoundNBT nbt) {
        super.load(state, nbt);

        for (SoundRemoverType type : SoundRemoverType.values()) {

            if (type.getId().equals(nbt.getInt("soundRemoverType"))) soundRemoverType = type;
        }

    }

    @NotNull
    @Override
    public CompoundNBT save(CompoundNBT nbt) {
        super.save(nbt);

        nbt.putInt("soundRemoverType", soundRemoverType.getId());

        return nbt;
    }

    public void setSoundRemoverTier(SoundRemoverType soundRemoverType) {
        this.soundRemoverType = soundRemoverType;
    }

    public void openSoundRemover(SoundRemoverTile tile, PlayerEntity player, World world) {
        if (world.isClientSide()) return;
        if (player.getItemInHand(Hand.MAIN_HAND).getItem() instanceof SoundRemoverUpgradeItem && !this.getSoundRemoverType().equals(SoundRemoverType.TIER4)){
            switch (this.getSoundRemoverType()) {
                case TIER4:
                    break;
                case TIER1:
                    player.inventory.removeItem(player.inventory.selected, 1);
                    this.setSoundRemoverTier(SoundRemoverType.TIER2);
                    break;
                case TIER2:
                    player.inventory.removeItem(player.inventory.selected, 1);
                    this.setSoundRemoverTier(SoundRemoverType.TIER3);
                    break;
                case TIER3:
                    player.inventory.removeItem(player.inventory.selected, 1);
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
