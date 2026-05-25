package net.rikoxcode.createsteampack.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.effect.MobEffectInstance;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.effect.ModEffects;
import net.rikoxcode.createsteampack.item.custom.Steampack;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(CreateSteampack.MODID);

    // Items
    public static final DeferredItem<Item> RED_DIAMOND = (DeferredItem<Item>) ITEMS.register("red_diamond",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Steampack> STEAMPACK = (DeferredItem<Steampack>) ITEMS.register("steampack",
            () -> new Steampack(new Item.Properties().stacksTo(1)));

    public static final DeferredItem<Item> GRAS_CLUMPS = (DeferredItem<Item>) ITEMS.register("gras_clumps",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DRIED_GRAS_CLUMPS = (DeferredItem<Item>) ITEMS.register("dried_gras_clumps",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3)
                    .saturationModifier(0.3f)
                    .effect(() -> new MobEffectInstance(ModEffects.BLURRYNESS, 20 * 30), 1.0f)
                    .build())));

    public static final DeferredItem<Item> GRAS_SICKLE = (DeferredItem<Item>) ITEMS.register("gras_sickle",
            () -> new Item(new Item.Properties().durability(200).stacksTo(1)));

    // Register function
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
