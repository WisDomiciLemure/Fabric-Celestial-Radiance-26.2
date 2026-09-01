package net.wisdomicilemure.celestialradiance.recipe.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.wisdomicilemure.celestialradiance.recipe.ModRecipes;

import java.util.List;

public record ImbuementAltarRecipe(
        List<Ingredient> inputItems,
        //Ingredient imbuementBase, Ingredient imbuementMaterial,
                                   ItemStackTemplate output) implements Recipe<ImbuementAltarRecipeInput> {


    public static MapCodec<ImbuementAltarRecipe> CODEC = RecordCodecBuilder.mapCodec(
            inst -> inst.group(

                Ingredient.CODEC.listOf().fieldOf("ingredients")
                        .forGetter(ImbuementAltarRecipe::inputItems),

                ItemStackTemplate.CODEC.fieldOf("result")
                        .forGetter(ImbuementAltarRecipe::output)

    ).apply(inst, ImbuementAltarRecipe::new));

    public static StreamCodec<RegistryFriendlyByteBuf, ImbuementAltarRecipe> STREAM_CODEC =
            StreamCodec.composite(
                    Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()),
                    ImbuementAltarRecipe::inputItems,

                    ItemStackTemplate.STREAM_CODEC,
                    ImbuementAltarRecipe::output,

                    ImbuementAltarRecipe::new);

    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.addAll(inputItems);
        return list;
    }


    @Override
    public boolean matches(ImbuementAltarRecipeInput input, Level level) {
        if (level.isClientSide()) {
            return false;
        }

        for (int i = 0; i < inputItems.size(); i++) {
            if(!inputItems.get(i).test(input.getItem(i))) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(ImbuementAltarRecipeInput input) {
        return output.create().copy();
    }

    @Override
    public boolean showNotification() {
        return true;
    }

    @Override
    public String group() {
        return "Imbuing";
    }

    @Override
    public RecipeSerializer<? extends Recipe<ImbuementAltarRecipeInput>> getSerializer() {
        return ModRecipes.IMBUEMENT_ALTAR_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<ImbuementAltarRecipeInput>> getType() {
        return ModRecipes.IMBUEMENT_ALTAR_TYPE;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
