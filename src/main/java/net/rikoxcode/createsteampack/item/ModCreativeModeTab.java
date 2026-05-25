package net.rikoxcode.createsteampack.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CreateSteampack.MODID);

    public static final Supplier<CreativeModeTab> CREATE_STEAMPACK_TAB = CREATIVE_MODE_TABS.register("createsteampack_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RED_DIAMOND.get()))
                    .title(Component.translatable("creativetab.createsteampack.createsteampack_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        // items
                        output.accept(ModItems.RED_DIAMOND);
                        output.accept(ModItems.STEAMPACK);
                        output.accept(ModItems.GRAS_SICKLE);
                        output.accept(ModItems.GRAS_CLUMPS);
                        output.accept(ModItems.DRIED_GRAS_CLUMPS);

                        // blocks
                        output.accept(ModBlocks.DEEPSLATE_RED_DIAMOND_ORE);
                        output.accept(ModBlocks.RED_DIAMOND_ORE);
                        output.accept(ModBlocks.RED_DIAMOND_BLOCK);
                        output.accept(ModBlocks.STEAMPACK_LOADER);
                        output.accept(ModBlocks.GRAS_PLANT);
                    }))
                    .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
