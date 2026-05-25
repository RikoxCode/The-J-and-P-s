package net.rikoxcode.thejandps.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.rikoxcode.thejandps.TheJAndPsMod;
import net.rikoxcode.thejandps.effect.ModEffects;

public class ModItems {
    public static final Item GRAS_CLUMPS = register("gras_clumps", new Item(new Item.Settings()));

    public static final Item DRIED_GRAS_CLUMPS = register("dried_gras_clumps", new Item(new Item.Settings().food(new FoodComponent.Builder()
            .nutrition(3)
            .saturationModifier(0.3f)
            .statusEffect(new StatusEffectInstance(
                    Registries.STATUS_EFFECT.getEntry(ModEffects.BLURRYNESS),
                    20 * 30), 1.0f)
            .build())));

    public static final Item GRAS_SICKLE = register("gras_sickle", new Item(new Item.Settings().maxDamage(200).maxCount(1)));

    private static Item register(String id, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(TheJAndPsMod.MOD_ID, id), item);
    }

    public static void register() {
    }
}
