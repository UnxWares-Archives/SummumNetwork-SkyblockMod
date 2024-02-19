package fr.summumnetwork.skyblockmod.core.utils;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.inventory.container.ChestContainer;
import net.minecraft.inventory.container.RepairContainer;
import net.minecraft.inventory.container.SimpleNamedContainerProvider;
import net.minecraft.inventory.container.WorkbenchContainer;
import net.minecraft.stats.Stats;
import net.minecraft.util.IWorldPosCallable;
import net.minecraft.util.text.TranslationTextComponent;

public class NativeGUIOpenUtils {

    public static void openEnderChest(ServerPlayerEntity player){
        player.openContainer(new SimpleNamedContainerProvider((p_226928_1_, p_226928_2_, p_226928_3_) -> {
            return ChestContainer.createGeneric9X3(p_226928_1_, p_226928_2_, player.getInventoryEnderChest());
        }, new TranslationTextComponent("container.enderchest")));
    }

    public static void openCraftingTable(ServerPlayerEntity player){
        player.openContainer(new SimpleNamedContainerProvider((p_220270_2_, p_220270_3_, p_220270_4_) -> {
            return new WorkbenchContainer(p_220270_2_, p_220270_3_);
        }, new TranslationTextComponent("container.crafting")));
        player.addStat(Stats.INTERACT_WITH_CRAFTING_TABLE);
    }

    public static void openAnvil(ServerPlayerEntity player){
        player.openContainer(new SimpleNamedContainerProvider((p_220272_2_, p_220272_3_, p_220272_4_) -> {
            return new RepairContainer(p_220272_2_, p_220272_3_);
        }, new TranslationTextComponent("container.repair")));
        player.addStat(Stats.INTERACT_WITH_ANVIL);
    }
}
