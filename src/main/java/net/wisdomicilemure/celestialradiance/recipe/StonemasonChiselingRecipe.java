package net.wisdomicilemure.celestialradiance.recipe;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class StonemasonChiselingRecipe  extends CustomRecipe {

    private final Ingredient chisel;
    private final Ingredient stone_material;
    private final ItemStack result;

    public StonemasonChiselingRecipe(final Ingredient chisel, final Ingredient stone_material, final ItemStack result) {
        this.chisel = chisel;
        this.stone_material = stone_material;
        this.result = result;
    }



    //I don't know if this is needed, but I still need to figure out how to make the chisel be its own crafting remainder
    //Look at duplicating books as a reference


    @Override
    public boolean matches(final CraftingInput input, final Level level) {
        return false;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        return null;
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return null;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        return super.getRemainingItems(input);
    }
}
