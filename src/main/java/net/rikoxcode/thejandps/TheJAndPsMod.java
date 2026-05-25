package net.rikoxcode.thejandps;

import net.fabricmc.api.ModInitializer;
import net.rikoxcode.thejandps.block.ModBlocks;
import net.rikoxcode.thejandps.effect.ModEffects;
import net.rikoxcode.thejandps.item.ModCreativeTab;
import net.rikoxcode.thejandps.item.ModItems;

public class TheJAndPsMod implements ModInitializer {
    public static final String MOD_ID = "thejandps";

    @Override
    public void onInitialize() {
        ModEffects.register();
        ModBlocks.register();
        ModItems.register();
        ModCreativeTab.register();
    }
}
