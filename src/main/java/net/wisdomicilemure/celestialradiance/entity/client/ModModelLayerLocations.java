package net.wisdomicilemure.celestialradiance.entity.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;

public class ModModelLayerLocations {
    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }

    public static final ModelLayerLocation GIRAFFE =
            new ModelLayerLocation(id("spirit_warrior"), "main");


}
