package net.rikoxcode.createsteampack.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CreateSteampack.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.RED_DIAMOND.get());
        basicItem(ModItems.STEAMPACK.get());
        basicItem(ModItems.GRAS_SICKLE.get());
        basicItem(ModItems.GRAS_CLUMPS.get());
        basicItem(ModItems.DRIED_GRAS_CLUMPS.get());
    }
}
