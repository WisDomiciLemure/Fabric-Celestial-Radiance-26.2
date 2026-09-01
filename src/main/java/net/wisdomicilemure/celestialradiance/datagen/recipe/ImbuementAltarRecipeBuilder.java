package net.wisdomicilemure.celestialradiance.datagen.recipe;

import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.wisdomicilemure.celestialradiance.recipe.custom.ImbuementAltarRecipe;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class ImbuementAltarRecipeBuilder implements RecipeBuilder {

    private final RecipeCategory category;
    private final ItemStackTemplate imbuementResult;
    private final List<Ingredient> inputItems;
    //private final Ingredient imbuementBase, imbuementMaterial;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    private @Nullable String group;

    private ImbuementAltarRecipeBuilder(RecipeCategory category,
                                        List<Ingredient> inputItems,
                                        //Ingredient imbuementBase, Ingredient imbuementMaterial,
                                        ItemStackTemplate imbuementResult) {
        this.category = category;
        this.imbuementResult = imbuementResult;
        this.inputItems = inputItems;
        //this.imbuementBase = imbuementBase;
        //this.imbuementMaterial = imbuementMaterial;
    }

    public static ImbuementAltarRecipeBuilder imbuementAltar(RecipeCategory category,
                                                             List<Ingredient> inputItems,
                                                             //Ingredient imbuementBase, Ingredient imbuementMaterial,
                                                             ItemLike imbuementResult, int count) {
        return new ImbuementAltarRecipeBuilder(category,
                inputItems,
                //imbuementBase, imbuementMaterial,
                new ItemStackTemplate(imbuementResult.asItem(), count));
    }

    public static ImbuementAltarRecipeBuilder imbuementAltar(RecipeCategory category,
                                                             List<Ingredient> inputItems,
                                                             //Ingredient imbuementBase, Ingredient imbuementMaterial,
                                                             ItemLike imbuementResult) {
        return new ImbuementAltarRecipeBuilder(category,
                inputItems,
                //imbuementBase, imbuementMaterial,
                new ItemStackTemplate(imbuementResult.asItem()));
    }


    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        advancementBuilder.unlockedBy(name, criterion);
        return this;
    }

    @Override
    public RecipeBuilder group(@Nullable String group) {
        this.group = group;
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(this.imbuementResult);
    }

    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> id) {
        ImbuementAltarRecipe recipe = new ImbuementAltarRecipe(
                this.inputItems,
                //this.inputItems, this.imbuementResult
                this.imbuementResult
        );
        //ImbuementAltarRecipe recipe = new ImbuementAltarRecipe(this.imbuementBase, this.imbuementMaterial, this.imbuementResult);
        output.accept(id, recipe, this.advancementBuilder.build(output, id, this.category));
    }
}
