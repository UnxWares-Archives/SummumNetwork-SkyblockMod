package fr.summumnetwork.skyblockmod.common.items;

import fr.summumnetwork.skyblockmod.core.enums.CrateType;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.*;
import net.minecraft.world.IWorldReader;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class CrateKeyItem extends Item {

    public CrateKeyItem(Properties p_i48487_1_) {
        super(p_i48487_1_);
    }

    @Override
    public boolean doesSneakBypassUse(ItemStack stack, IWorldReader world, BlockPos pos, PlayerEntity player) {
        return true;
    }

    @Override
    public void appendHoverText(ItemStack p_77624_1_, @Nullable World p_77624_2_, List<ITextComponent> p_77624_3_, ITooltipFlag p_77624_4_) {
        super.appendHoverText(p_77624_1_, p_77624_2_, p_77624_3_, p_77624_4_);

        if (p_77624_1_.getTag() != null) {
            String type = p_77624_1_.getTag().getString("crateType");

            p_77624_3_.add(new StringTextComponent(new TranslationTextComponent("tooltip.summumskyblockmod.crate_key").getString() + TextFormatting.GOLD + new TranslationTextComponent("tooltip.summumskyblockmod.crate_key." + type).getString()));

        }
    }

    public void setType(CrateType type, ItemStack stack) {
        CompoundNBT nbt;

        if (stack.hasTag()) {
            nbt = stack.getTag();
        } else {
            nbt = new CompoundNBT();
        }

        nbt.putString("crateType", type.getId());

        stack.setTag(nbt);
    }

    public CrateType getType(ItemStack stack) {
        CompoundNBT nbt;

        if (stack.hasTag()) {
            nbt = stack.getTag();
        } else {
            nbt = new CompoundNBT();
        }

        for (CrateType type : CrateType.values()) {

            if (type.getId().equals(nbt.getString("crateType"))) return type;
        }

        return null;
    }
}
