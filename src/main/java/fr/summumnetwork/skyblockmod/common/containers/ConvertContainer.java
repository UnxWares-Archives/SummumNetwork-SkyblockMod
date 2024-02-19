package fr.summumnetwork.skyblockmod.common.containers;

import fr.summumnetwork.skyblockmod.core.registries.ContainersRegistry;
import fr.summumnetwork.skyblockmod.core.registries.ItemsRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.container.Container;
import net.minecraft.inventory.container.INamedContainerProvider;
import net.minecraft.inventory.container.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TranslationTextComponent;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraftforge.items.wrapper.PlayerInvWrapper;

import javax.annotation.Nullable;

public class ConvertContainer extends Container {

    private final ConvertSlot convertSlot;

    public ConvertContainer(int windowId, PlayerInventory playerInventory) {
        super(ContainersRegistry.CONVERT.get(), windowId);

        PlayerInvWrapper playerForgeInventory = new PlayerInvWrapper(playerInventory);

        for (int i = 0; i < 9; i++) {
            this.addSlot(new SlotItemHandler(playerForgeInventory, i, (int) (49 + (double) i * 18), 185));
        }

        for (int j = 0; j < 3; j++) {
            for (int i = 0; i < 9; i++) {
                this.addSlot(new SlotItemHandler(playerForgeInventory, i + j * 9 + 9, (int) (49 + (double) i * 18), (int) (127 + j * 18)));
            }
        }

        this.addSlot(this.convertSlot = new ConvertSlot(playerInventory.player));
    }


    @Override
    public ItemStack transferStackInSlot(PlayerEntity player, int slot) {
        Slot sourceSlot = this.inventorySlots.get(slot);
        if (sourceSlot == null || !sourceSlot.getHasStack()) {
            return ItemStack.EMPTY;
        }
        ItemStack sourceStack = sourceSlot.getStack();
        ItemStack copyOfSourceStack = sourceStack.copy();

        if (slot < 36) {
            if (!this.mergeItemStack(sourceSlot.getStack(), 36, 36 + 1, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (!this.mergeItemStack(sourceSlot.getStack(), 0, 36, false)) {
                return ItemStack.EMPTY;
            }
        }

        if (sourceStack.isEmpty()) {
            sourceSlot.putStack(ItemStack.EMPTY);
        } else {
            sourceSlot.onSlotChanged();
        }

        sourceSlot.onTake(player, sourceStack);
        return copyOfSourceStack;
    }

    public ConvertSlot getConvertSlot() {
        return convertSlot;
    }

    @Override
    public boolean canInteractWith(PlayerEntity playerEntity) {
        return true;
    }

    public static class ConvertSlot extends Slot {

        private static IInventory emptyInventory = new Inventory(0);

        private final PlayerEntity player;
        private final int width;
        private final int height;

        public ConvertSlot(PlayerEntity player) {
            super(emptyInventory, 0, 103, 63);

            this.player = player;
            this.width = 51;
            this.height = 51;
        }

        @Override
        public void putStack(ItemStack stack) {
            if (stack.getItem() == ItemsRegistry.COIN.get() && !this.player.world.isRemote) {
                // TODO: CONVERT COINS
                /*DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> () -> {
                    SkyblockMod.LOGGER.info(WebsiteAPI.getUserInfo(player.getStringUUID()));
                });*/
            }
        }

        @Override
        public void onSlotChange(ItemStack p_75220_1_, ItemStack p_75220_2_) {}

        @Override
        public int getSlotStackLimit() {
            return Integer.MAX_VALUE;
        }

        @Override
        public int getItemStackLimit(ItemStack stack) {
            return Integer.MAX_VALUE;
        }

        @Override
        public ItemStack getStack() {
            return ItemStack.EMPTY;
        }

        @Override
        public boolean canTakeStack(PlayerEntity p_82869_1_) {
            return false;
        }

        @Override
        public boolean isItemValid(ItemStack stack) {
            return stack.getItem() == ItemsRegistry.COIN.get();
        }

        @Override
        public ItemStack decrStackSize(int amount) {
            return ItemStack.EMPTY;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }

    public static class Provider implements INamedContainerProvider {

        @Override
        public ITextComponent getDisplayName() {
            return new TranslationTextComponent("container.convert");
        }

        @Nullable
        @Override
        public Container createMenu(int p_createMenu_1_, PlayerInventory p_createMenu_2_, PlayerEntity p_createMenu_3_) {
            return new ConvertContainer(p_createMenu_1_, p_createMenu_2_);
        }
    }
}
