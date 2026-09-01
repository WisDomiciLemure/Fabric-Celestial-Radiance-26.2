package net.wisdomicilemure.celestialradiance.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;

public class ModEffects {






    private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect) {
        return Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT,
                Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, name), effect);
    }

    public static void registerModEffects() {
        CelestialRadiance.LOGGER.info("Registering Mod Effects for " + CelestialRadiance.MOD_ID);
    }
}
