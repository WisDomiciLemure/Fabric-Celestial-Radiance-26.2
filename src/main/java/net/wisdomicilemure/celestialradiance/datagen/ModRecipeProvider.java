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
import net.wisdomicilemure.celestialradiance.tags.ModTags;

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
                ItemLike CHISELS =
                        //ModItems.STONEMASONS_ CHISEL
                        ModItems.FLINT_CHISEL
                ;
                List<ItemLike> CHISELABLE_STONE =
                        List.of(
                                Items.STONE,
                                Items.DIORITE,
                                Items.DEEPSLATE,
                                Items.TUFF,
                                Items.GRANITE,
                                Items.ANDESITE
                        )
                        ;

                shapeless(RecipeCategory.TOOLS, ModItems.FLINT_SHARD, 6)
                        .requires(Items.FLINT)
                        .requires(Items.FLINT)
                        .unlockedBy(getHasName(Items.FLINT), has(Items.FLINT))
                        .group("stonemasonry")
                        .save(recipeOutput, "flint_shard");
                shaped(RecipeCategory.TOOLS, ModItems.FLINT_CHISEL_HEAD)
                        .define('N', ModItems.FLINT_SHARD)
                        .pattern("N")
                        .pattern("N")
                        .unlockedBy(getHasName(ModItems.FLINT_SHARD), has(ModItems.FLINT_SHARD))
                        .group("stonemasonry")
                        .save(recipeOutput, "flint_chisel_head");
                shaped(RecipeCategory.TOOLS, ModItems.FLINT_CHISEL)
                        .define('H', ModItems.FLINT_CHISEL_HEAD)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(ModItems.FLINT_CHISEL_HEAD), has(ModItems.FLINT_CHISEL_HEAD))
                        .group("stonemasonry")
                        .save(recipeOutput, "flint_chisel");



                shapeless(RecipeCategory.MISC, ModItems.STONE_BLANK, 9)
                        .requires(CHISELS)
                        .requires(Items.STONE)
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stone_blank");


                shaped(RecipeCategory.MISC, ModItems.STONE_BOWL, 3)
                        .define('H', CHISELS)
                        .define('S', ModTags.Items.CAN_CHISEL)
                        .pattern("S S")
                        .pattern(" SH")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stone_bowl");

                shaped(RecipeCategory.MISC, ModItems.STONE_ROD, 4)
                        .define('H', CHISELS)
                        .define('S', ModTags.Items.CAN_CHISEL)
                        .pattern("S ")
                        .pattern("SH")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stone_rod");
                /*
                shaped(RecipeCategory.MISC, ModItems.GRANITE_ROD, 4)
                        .define('H', CHISELS)
                        .define('S', Items.GRANITE)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.DIORITE_ROD)
                        .define('H', CHISELS)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.ANDESITE_ROD)
                        .define('H', CHISELS)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.DEEPSLATE_ROD)
                        .define('H', CHISELS)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "stonemasons_chisel");
                shaped(RecipeCategory.MISC, ModItems.TUFF_ROD)
                        .define('H', CHISELS)
                        .define('S', Items.STICK)
                        .pattern("H")
                        .pattern("S")
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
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
