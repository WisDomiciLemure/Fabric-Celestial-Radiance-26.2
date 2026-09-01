package net.wisdomicilemure.celestialradiance.particle;

import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;

public class ModParticles {



    private static SimpleParticleType registerParticle(String name, SimpleParticleType particleType) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, name), particleType);
    }


    public static void registerModParticles() {
        CelestialRadiance.LOGGER.info("Registering Mod Particles for " + CelestialRadiance.MOD_ID);
    }

}
