package net.rikoxcode.createsteampack.block.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.block.ModBlocks;
import net.rikoxcode.createsteampack.block.entity.custom.SteampackLoaderBlockEntity;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CreateSteampack.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SteampackLoaderBlockEntity>> STEAMPACK_LOADER =
            BLOCK_ENTITY_TYPES.register("steampack_loader", () ->
                    BlockEntityType.Builder.of(SteampackLoaderBlockEntity::new, ModBlocks.STEAMPACK_LOADER.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_TYPES.register(eventBus);
    }
}

