package net.rikoxcode.createsteampack.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.item.custom.Steampack;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(CreateSteampack.MODID);

    // Items
    public static final DeferredItem<Item> RED_DIAMOND = (DeferredItem<Item>) ITEMS.register("red_diamond",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Steampack> STEAMPACK = (DeferredItem<Steampack>) ITEMS.register("steampack",
            () -> new Steampack(new Item.Properties().stacksTo(1)));

    // Register function
    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
