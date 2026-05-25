package net.rikoxcode.createsteampack.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, CreateSteampack.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.RED_DIAMOND_BLOCK);
        blockWithItem(ModBlocks.RED_DIAMOND_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_RED_DIAMOND_ORE);

        getVariantBuilder(ModBlocks.GRAS_PLANT.get()).forAllStates(state -> ConfiguredModel.builder()
                .modelFile(models().cross("gras_plant_stage_" + state.getValue(net.rikoxcode.createsteampack.block.custom.GrasPlantBlock.STAGE),
                                mcLoc("block/fern"))
                        .renderType("cutout"))
                .build());

        itemModels().withExistingParent("gras_plant", modLoc("block/gras_plant_stage_4"));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock){
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
