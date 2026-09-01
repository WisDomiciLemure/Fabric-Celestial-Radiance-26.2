package net.wisdomicilemure.celestialradiance;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.block.entity.ModBlockEntities;
import net.wisdomicilemure.celestialradiance.creativemodetab.ModCreativeModeTabs;
import net.wisdomicilemure.celestialradiance.entity.ModEntities;
import net.wisdomicilemure.celestialradiance.item.ModItems;
import net.wisdomicilemure.celestialradiance.menu.ModMenuTypes;
import net.wisdomicilemure.celestialradiance.recipe.ModRecipes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CelestialRadiance implements ModInitializer {
	public static final String MOD_ID = "celestialradiance";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModCreativeModeTabs.registerModCreativeModeTabs();
        ModMenuTypes.registerModMenuTypes();

        ModItems.registerModItems();
        ModBlocks.registerModBlocks();

        ModBlockEntities.registeringModBlockEntities();

        ModEntities.registeringModEntities();

        //FabricDefaultAttributeRegistry.register(ModEntities.SPIRIT_WARRIOR, SpiritWarriorEntity.createAttributes());

        ModRecipes.registerModRecipes();

	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
