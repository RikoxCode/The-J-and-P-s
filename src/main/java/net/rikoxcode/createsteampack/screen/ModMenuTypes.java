package net.rikoxcode.createsteampack.screen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;
import net.rikoxcode.createsteampack.screen.custom.SteampackLoaderMenu;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(Registries.MENU, CreateSteampack.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<SteampackLoaderMenu>> STEAMPACK_LOADER_MENU =
            MENU_TYPES.register("steampack_loader", () -> IMenuTypeExtension.create(SteampackLoaderMenu::new));

    public static void register(IEventBus eventBus) {
        MENU_TYPES.register(eventBus);
    }
}

