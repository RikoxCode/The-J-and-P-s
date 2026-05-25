package net.rikoxcode.createsteampack.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.block.custom.GrasPlantBlock;
import net.rikoxcode.createsteampack.block.custom.SteampackLoader;
import net.rikoxcode.createsteampack.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.createBlocks(CreateSteampack.MODID);

    public static final DeferredBlock<Block> RED_DIAMOND_ORE = registerBlock("red_diamond_ore", () -> new Block(BlockBehaviour.Properties.of()
            .strength(4f)
            .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DEEPSLATE_RED_DIAMOND_ORE = registerBlock("deepslate_red_diamond_ore", () -> new Block(BlockBehaviour.Properties.of()
            .strength(5f)
            .requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RED_DIAMOND_BLOCK = registerBlock("red_diamond_block", () -> new Block(BlockBehaviour.Properties.of()
            .strength(3f)
            .requiresCorrectToolForDrops()));

    public static final DeferredBlock<SteampackLoader> STEAMPACK_LOADER = registerBlock("steampack_loader", () -> new SteampackLoader(BlockBehaviour.Properties.of()
            .strength(3.5f)
            .requiresCorrectToolForDrops()));

    public static final DeferredBlock<GrasPlantBlock> GRAS_PLANT = registerBlock("gras_plant", () -> new GrasPlantBlock(BlockBehaviour.Properties.of()
            .noCollission()
            .instabreak()
            .sound(SoundType.GRASS)
            .replaceable()
            .randomTicks()));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = (DeferredBlock<T>) BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);

        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
