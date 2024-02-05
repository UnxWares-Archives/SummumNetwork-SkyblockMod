package fr.summumnetwork.skyblockmod.common.tiles;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import fr.summumnetwork.skyblockmod.core.enums.CrateType;
import fr.summumnetwork.skyblockmod.core.enums.SoundRemoverType;
import fr.summumnetwork.skyblockmod.core.network.NetworkRegistry;
import fr.summumnetwork.skyblockmod.core.network.server.SOpenCratePacket;
import fr.summumnetwork.skyblockmod.core.registries.TileEntitiesRegistry;
import fr.summumnetwork.skyblockmod.server.gameplay.crates.CrateManager;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.ListNBT;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.PacketDistributor;
import net.minecraftforge.fml.server.ServerLifecycleHooks;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.*;

public class SoundRemoverTile extends TileEntity {

    private SoundRemoverType soundRemoverType;

    private boolean blockDisabled;

    public SoundRemoverTile() {
        super(TileEntitiesRegistry.SOUND_REMOVER_TILE.get());
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            blockDisabled = true;
        });
        DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> () -> {

        });
    }

    @Override
    public void load(BlockState state, CompoundNBT nbt) {
        super.load(state, nbt);

        if (isBlockDisabled()) return;

        for (SoundRemoverType type : SoundRemoverType.values()) {

            if (type.getId().equals(nbt.getString("soundRemoverType"))) soundRemoverType = type;
        }

    }

    @NotNull
    @Override
    public CompoundNBT save(CompoundNBT nbt) {
        super.save(nbt);

        if (isBlockDisabled()) return nbt;

        nbt.putString("soundRemoverType", soundRemoverType.getId());

        return nbt;
    }

    public void setSoundRemoverTier(SoundRemoverType soundRemoverType) {
        if (isBlockDisabled()) return;
        this.soundRemoverType = soundRemoverType;
    }

    public void openSoundRemover(SoundRemoverTile tile, PlayerEntity player) {
        SkyblockMod.LOGGER.info("OPENED");
        //NetworkRegistry.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player.getServer().getPlayerList().getPlayer(player.getUUID())), new SOpenCratePacket(this.getLoots(), rewards.get(player.getGameProfile().getName())));
    }

    public SoundRemoverType getSoundRemoverType() {
        if (isBlockDisabled()) return null;
        return soundRemoverType;
    }

    public boolean isBlockDisabled() {
        return blockDisabled;
    }
}
