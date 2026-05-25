package net.rikoxcode.thejandps.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.rikoxcode.thejandps.TheJAndPsMod;
import net.rikoxcode.thejandps.block.ModBlocks;

public class ModCreativeTab {
    public static ItemGroup THE_J_AND_PS_GROUP;

    public static void register() {
        THE_J_AND_PS_GROUP = Registry.register(
                Registries.ITEM_GROUP,
                Identifier.of(TheJAndPsMod.MOD_ID, "the_j_and_ps"),
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(ModItems.GRAS_SICKLE))
                        .displayName(Text.translatable("itemGroup.thejandps.the_j_and_ps"))
                        .entries((context, entries) -> {
                            entries.add(ModItems.GRAS_SICKLE);
                            entries.add(ModItems.GRAS_CLUMPS);
                            entries.add(ModItems.DRIED_GRAS_CLUMPS);
                            entries.add(ModBlocks.GRAS_PLANT);
                        })
                        .build()
        );
    }
}
