package net.rikoxcode.createsteampack.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rikoxcode.createsteampack.CreateSteampack;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(net.minecraft.core.registries.Registries.MOB_EFFECT, CreateSteampack.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> BLURRYNESS = MOB_EFFECTS.register("blurryness",
            () -> new MobEffect(MobEffectCategory.NEUTRAL, 0x91A7FF));

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
