package net.rikoxcode.createsteampack.block.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.rikoxcode.createsteampack.block.entity.ModBlockEntities;
import net.rikoxcode.createsteampack.item.custom.Steampack;
import net.rikoxcode.createsteampack.screen.custom.SteampackLoaderMenu;
import net.minecraft.core.particles.DustParticleOptions;
import org.joml.Vector3f;

public class SteampackLoaderBlockEntity extends BlockEntity implements MenuProvider {
    private static final int TANK_CAPACITY = 8000;
    private static final int FLUID_PER_REFILL = 1000;
    private static final int SU_PER_REFILL = 3000;
    private static final int SU_TICK_RATE = 60;

    private int waterMb;
    private int lavaMb;
    private int suProgress;
    private boolean charging;

    private final ItemStackHandler itemHandler = new ItemStackHandler(1) {
        @Override
        protected void onContentsChanged(int slot) {
            if (!Steampack.needsRefill(getStackInSlot(slot))) {
                suProgress = 0;
                charging = false;
            }
            markUpdated();
        }

        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }

        @Override
        public boolean isItemValid(int slot, net.minecraft.world.item.ItemStack stack) {
            return stack.getItem() instanceof Steampack;
        }
    };

    private final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> waterMb;
                case 1 -> lavaMb;
                case 2 -> suProgress;
                case 3 -> SU_PER_REFILL;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> waterMb = value;
                case 1 -> lavaMb = value;
                case 2 -> suProgress = value;
                default -> {
                }
            }
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public SteampackLoaderBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.STEAMPACK_LOADER.get(), pos, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, SteampackLoaderBlockEntity blockEntity) {
        if (level.isClientSide()) {
            return;
        }

        ItemStack stack = blockEntity.itemHandler.getStackInSlot(0);

        if (!stack.isEmpty() && !Steampack.needsRefill(stack)) {
            blockEntity.ejectSteampack();
            return;
        }

        boolean canCharge = blockEntity.canCharge(stack);

        if (!canCharge) {
            if (blockEntity.suProgress != 0) {
                blockEntity.suProgress = 0;
                blockEntity.setChanged();
            }

            if (blockEntity.charging) {
                blockEntity.charging = false;
                blockEntity.markUpdated();
            }
            return;
        }

        if (!blockEntity.charging) {
            blockEntity.charging = true;
            blockEntity.markUpdated();
        }

        blockEntity.suProgress = Math.min(SU_PER_REFILL, blockEntity.suProgress + SU_TICK_RATE);
        blockEntity.setChanged();

        if (level instanceof ServerLevel serverLevel && serverLevel.getGameTime() % 3L == 0L) {
            blockEntity.spawnChargingParticles(serverLevel);
        }

        if (blockEntity.suProgress >= SU_PER_REFILL) {
            blockEntity.suProgress = 0;
            blockEntity.waterMb -= FLUID_PER_REFILL;
            blockEntity.lavaMb -= FLUID_PER_REFILL;
            Steampack.addCharge(stack, Steampack.CHARGE_PER_REFILL);

            if (!Steampack.needsRefill(stack)) {
                blockEntity.ejectSteampack();
                return;
            }

            blockEntity.charging = blockEntity.canCharge(stack);
            blockEntity.markUpdated();
        }
    }

    public boolean tryFillWater() {
        if (waterMb + 1000 > TANK_CAPACITY) {
            return false;
        }

        waterMb += 1000;
        charging = canCharge(itemHandler.getStackInSlot(0));
        markUpdated();
        return true;
    }

    public boolean tryFillLava() {
        if (lavaMb + 1000 > TANK_CAPACITY) {
            return false;
        }

        lavaMb += 1000;
        charging = canCharge(itemHandler.getStackInSlot(0));
        markUpdated();
        return true;
    }

    public boolean isFluidInputSide(Direction side) {
        return side != null && side.getAxis().isHorizontal();
    }

    public boolean hasSteampack() {
        return !itemHandler.getStackInSlot(0).isEmpty();
    }

    public ItemStack getDisplayedSteampack() {
        return itemHandler.getStackInSlot(0);
    }

    public boolean tryInsertSteampack(ItemStack stack) {
        if (hasSteampack() || !(stack.getItem() instanceof Steampack)) {
            return false;
        }

        itemHandler.setStackInSlot(0, stack.copyWithCount(1));
        suProgress = 0;
        charging = canCharge(itemHandler.getStackInSlot(0));
        markUpdated();
        return true;
    }

    public ItemStack removeSteampack() {
        ItemStack removed = itemHandler.extractItem(0, 1, false);
        if (!removed.isEmpty()) {
            suProgress = 0;
            charging = false;
            markUpdated();
        }

        return removed;
    }

    public void dropContainedSteampack() {
        ItemStack removed = removeSteampack();
        if (!removed.isEmpty() && level instanceof ServerLevel serverLevel) {
            Vec3 dropPos = Vec3.atCenterOf(worldPosition).add(0.0D, 0.85D, 0.0D);
            Containers.dropItemStack(serverLevel, dropPos.x, dropPos.y, dropPos.z, removed);
        }
    }

    public boolean isCharging() {
        return charging;
    }

    public int getWaterMbStored() {
        return waterMb;
    }

    public int getLavaMbStored() {
        return lavaMb;
    }

    private boolean canCharge(ItemStack stack) {
        return stack.getItem() instanceof Steampack
                && Steampack.needsRefill(stack)
                && waterMb >= FLUID_PER_REFILL
                && lavaMb >= FLUID_PER_REFILL;
    }

    private void ejectSteampack() {
        dropContainedSteampack();
    }

    private void spawnChargingParticles(ServerLevel level) {
        Vec3 target = Vec3.atCenterOf(worldPosition).add(0.0D, 0.58D, 0.0D);
        spawnParticleFlow(level, Vec3.atLowerCornerOf(worldPosition).add(0.18D, 0.72D, 0.5D), target,
                new DustParticleOptions(new Vector3f(0.38F, 0.73F, 0.98F), 0.85F));
        spawnParticleFlow(level, Vec3.atLowerCornerOf(worldPosition).add(0.82D, 0.72D, 0.5D), target,
                new DustParticleOptions(new Vector3f(0.98F, 0.46F, 0.1F), 0.9F));
    }

    private void spawnParticleFlow(ServerLevel level, Vec3 start, Vec3 target, DustParticleOptions particle) {
        Vec3 velocity = target.subtract(start).scale(0.18D);
        level.sendParticles(particle, start.x, start.y, start.z, 0, velocity.x, velocity.y, velocity.z, 1.0D);
    }

    private void markUpdated() {
        setChanged();
        if (level != null) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    public ItemStackHandler getItemHandler() {
        return itemHandler;
    }

    public ContainerData getDataAccess() {
        return dataAccess;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.createsteampack.steampack_loader");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new SteampackLoaderMenu(containerId, playerInventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("water_mb", waterMb);
        tag.putInt("lava_mb", lavaMb);
        tag.putInt("su_progress", suProgress);
        tag.putBoolean("charging", charging);
        tag.put("inventory", itemHandler.serializeNBT(registries));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        waterMb = tag.getInt("water_mb");
        lavaMb = tag.getInt("lava_mb");
        suProgress = tag.getInt("su_progress");
        charging = tag.getBoolean("charging");
        itemHandler.deserializeNBT(registries, tag.getCompound("inventory"));
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }
}

