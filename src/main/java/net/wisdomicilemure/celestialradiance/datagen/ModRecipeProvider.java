package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.wisdomicilemure.celestialradiance.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                //List<ItemLike>

                shaped(RecipeCategory.TOOLS, ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('N', Items.IRON_NUGGET)
                        .pattern("N")
                        .pattern("N")
                        .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel_head");
                shaped(RecipeCategory.TOOLS, ModItems.STONEMASONS_CHISEL)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");


                /*
                shapeless(RecipeCategory.MISC, ModItems.STONE_BLANK, 9)
                        .requires(ModItems.STONEMASONS_CHISEL_HEAD)
                        .requires(Items.STONE)
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");

                shaped(RecipeCategory.MISC, ModItems.STONE_ROD, 4)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.STONE)
                        .pattern("S ")
                        .pattern("SH")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stone_rod");
                shaped(RecipeCategory.MISC, ModItems.GRANITE_ROD, 4)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.GRANITE)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.DIORITE_ROD)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.ANDESITE_ROD)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.DEEPSLATE_ROD)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.TUFF_ROD)
                        .define('H', ModItems.STONEMASONS_CHISEL_HEAD)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.STONEMASONS_CHISEL_HEAD), has(ModItems.STONEMASONS_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");

                 */
                //SpecialRecipeBuilder.special(

                //);
            }
        };
    }

    @Override
    public String getName() {
        return "Celestial Radiance Recipes";
    }
}
