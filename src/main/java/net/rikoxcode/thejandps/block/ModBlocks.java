package net.rikoxcode.thejandps.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.rikoxcode.thejandps.TheJAndPsMod;

public class ModBlocks {
    public static final Block GRAS_PLANT = register("gras_plant", new GrasPlantBlock(AbstractBlock.Settings.create()
            .mapColor(MapColor.DARK_GREEN)
            .replaceable()
            .noCollision()
            .breakInstantly()
            .sounds(BlockSoundGroup.GRASS)
            .pistonBehavior(PistonBehavior.DESTROY)
            .ticksRandomly()));

    private static Block register(String id, Block block) {
        Identifier identifier = Identifier.of(TheJAndPsMod.MOD_ID, id);
        Block registered = Registry.register(Registries.BLOCK, identifier, block);
        Registry.register(Registries.ITEM, identifier, new BlockItem(registered, new Item.Settings()));
        return registered;
    }

    public static void register() {
    }
}
