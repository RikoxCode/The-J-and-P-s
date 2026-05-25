package net.rikoxcode.createsteampack.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.List;

public class Steampack extends Item {
    public static final int MAX_CHARGE = 3000;
    public static final int CHARGE_PER_REFILL = 500;
    private static final String FLIGHT_TAG = "createsteampack_flight_enabled";

    public Steampack(Item.Properties properties){
        super(properties.stacksTo(1).durability(MAX_CHARGE));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack handStack = player.getItemInHand(usedHand);
        ItemStack chestStack = player.getItemBySlot(EquipmentSlot.CHEST);

        if (chestStack.isEmpty()) {
            player.setItemSlot(EquipmentSlot.CHEST, handStack.copyWithCount(1));
            handStack.shrink(1);
            return InteractionResultHolder.sidedSuccess(handStack, level.isClientSide());
        }

        if (chestStack.getItem() instanceof Steampack) {
            player.setItemInHand(usedHand, chestStack);
            player.setItemSlot(EquipmentSlot.CHEST, handStack.copyWithCount(1));
            return InteractionResultHolder.sidedSuccess(player.getItemInHand(usedHand), level.isClientSide());
        }

        return InteractionResultHolder.pass(handStack);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        Block clickedBlock = level.getBlockState(pContext.getClickedPos()).getBlock();

        // Do something...

        return super.useOn(pContext);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, net.minecraft.world.entity.Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);

        if (!(entity instanceof ServerPlayer player)) {
            return;
        }

        ItemStack chestStack = player.getItemBySlot(EquipmentSlot.CHEST);
        boolean wearingSteampack = ItemStack.isSameItemSameComponents(chestStack, stack) || chestStack.getItem() instanceof Steampack;

        if (!wearingSteampack || getCharge(chestStack) <= 0) {
            disableFlightIfNeeded(player);
            return;
        }

        enableFlight(player);

        if (!player.isCreative() && player.getAbilities().flying && player.tickCount % 20 == 0) {
            chestStack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(InteractionHand.MAIN_HAND));
            if (getCharge(chestStack) <= 0) {
                disableFlightIfNeeded(player);
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        tooltipComponents.add(Component.translatable("tooltip.createsteampack.steampack_charge", getCharge(stack), MAX_CHARGE)
                .withStyle(ChatFormatting.GRAY));
    }

    public static int getCharge(ItemStack stack) {
        return Math.max(0, MAX_CHARGE - stack.getDamageValue());
    }

    public static boolean needsRefill(ItemStack stack) {
        return stack.getItem() instanceof Steampack && getCharge(stack) < MAX_CHARGE;
    }

    public static void addCharge(ItemStack stack, int amount) {
        if (!(stack.getItem() instanceof Steampack) || amount <= 0) {
            return;
        }

        int newCharge = Math.min(MAX_CHARGE, getCharge(stack) + amount);
        stack.setDamageValue(MAX_CHARGE - newCharge);
    }

    private static void enableFlight(ServerPlayer player) {
        CompoundTag data = player.getPersistentData();
        if (data.getBoolean(FLIGHT_TAG)) {
            return;
        }

        player.getAbilities().mayfly = true;
        data.putBoolean(FLIGHT_TAG, true);
        player.onUpdateAbilities();
    }

    private static void disableFlightIfNeeded(ServerPlayer player) {
        if (player.isCreative() || player.isSpectator()) {
            return;
        }

        CompoundTag data = player.getPersistentData();
        if (!data.getBoolean(FLIGHT_TAG)) {
            return;
        }

        player.getAbilities().flying = false;
        player.getAbilities().mayfly = false;
        data.putBoolean(FLIGHT_TAG, false);
        player.onUpdateAbilities();
    }
}
