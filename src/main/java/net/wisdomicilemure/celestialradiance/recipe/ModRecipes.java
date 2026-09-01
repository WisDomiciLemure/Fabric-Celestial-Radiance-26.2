package net.wisdomicilemure.celestialradiance.recipe;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.recipe.custom.ImbuementAltarRecipe;

public class ModRecipes {

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }


    public static final RecipeSerializer<ImbuementAltarRecipe> IMBUEMENT_ALTAR_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "imbuing"),
            new RecipeSerializer<>(ImbuementAltarRecipe.CODEC, ImbuementAltarRecipe.STREAM_CODEC));

    public static final RecipeType<ImbuementAltarRecipe> IMBUEMENT_ALTAR_TYPE = Registry.register(
            BuiltInRegistries.RECIPE_TYPE, Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "imbuing"),
            new RecipeType<ImbuementAltarRecipe>() {
                @Override
                public String toString() {
                    return "imbuing";
                }
            });



    public static void registerModRecipes() {
        CelestialRadiance.LOGGER.info("Registering Mod Recipes for " + CelestialRadiance.MOD_ID);
    }
}
