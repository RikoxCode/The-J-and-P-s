package net.rikoxcode.createsteampack.screen.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;
import net.rikoxcode.createsteampack.block.entity.custom.SteampackLoaderBlockEntity;
import net.rikoxcode.createsteampack.screen.ModMenuTypes;

public class SteampackLoaderMenu extends AbstractContainerMenu {
    private final SteampackLoaderBlockEntity blockEntity;
    private final ContainerData data;

    public SteampackLoaderMenu(int containerId, Inventory playerInventory, FriendlyByteBuf extraData) {
        this(containerId, playerInventory, (SteampackLoaderBlockEntity) playerInventory.player.level().getBlockEntity(extraData.readBlockPos()));
    }

    public SteampackLoaderMenu(int containerId, Inventory playerInventory, SteampackLoaderBlockEntity blockEntity) {
        super(ModMenuTypes.STEAMPACK_LOADER_MENU.get(), containerId);
        this.blockEntity = blockEntity;

        ItemStackHandler itemHandler = blockEntity != null ? blockEntity.getItemHandler() : new ItemStackHandler(1);
        this.data = blockEntity != null ? blockEntity.getDataAccess() : new SimpleContainerData(4);

        addSlot(new SlotItemHandler(itemHandler, 0, 80, 24));

        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);

        addDataSlots(data);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }

        ItemStack stackInSlot = slot.getItem();
        itemstack = stackInSlot.copy();

        if (index < 1) {
            if (!this.moveItemStackTo(stackInSlot, 1, this.slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!this.moveItemStackTo(stackInSlot, 0, 1, false)) {
            return ItemStack.EMPTY;
        }

        if (stackInSlot.isEmpty()) {
            slot.set(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        return itemstack;
    }

    @Override
    public boolean stillValid(Player player) {
        if (blockEntity == null) {
            return false;
        }

        BlockPos pos = blockEntity.getBlockPos();
        return player.level().getBlockEntity(pos) == blockEntity && player.distanceToSqr(pos.getCenter()) <= 64.0D;
    }

    public int getWaterMb() {
        return data.get(0);
    }

    public int getLavaMb() {
        return data.get(1);
    }

    public int getSuProgress() {
        return data.get(2);
    }

    public int getSuPerRefill() {
        return Math.max(1, data.get(3));
    }

    public int getScaledProgress(int width) {
        return (int) ((long) getSuProgress() * width / getSuPerRefill());
    }

    private void addPlayerInventory(Inventory playerInventory) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                int slotIndex = column + row * 9 + 9;
                int x = 8 + column * 18;
                int y = 84 + row * 18;
                addSlot(new Slot(playerInventory, slotIndex, x, y));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        for (int slot = 0; slot < 9; slot++) {
            addSlot(new Slot(playerInventory, slot, 8 + slot * 18, 142));
        }
    }
}


