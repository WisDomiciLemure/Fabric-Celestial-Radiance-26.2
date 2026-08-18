package net.wisdomicilemure.celestialradiance;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.wisdomicilemure.celestialradiance.datagen.ModItemTagsProvider;
import net.wisdomicilemure.celestialradiance.datagen.ModModelProvider;
import net.wisdomicilemure.celestialradiance.datagen.ModRecipeProvider;

public class CelestialRadianceDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);

        pack.addProvider(ModRecipeProvider::new);

        pack.addProvider(ModItemTagsProvider::new);
	}
}
