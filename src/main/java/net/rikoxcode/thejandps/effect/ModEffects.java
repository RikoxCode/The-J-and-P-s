package net.rikoxcode.thejandps.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.rikoxcode.thejandps.TheJAndPsMod;

public class ModEffects {
    public static final StatusEffect BLURRYNESS = Registry.register(
            Registries.STATUS_EFFECT,
            Identifier.of(TheJAndPsMod.MOD_ID, "blurryness"),
            new BlurrynessEffect()
    );

    public static void register() {
    }
}
