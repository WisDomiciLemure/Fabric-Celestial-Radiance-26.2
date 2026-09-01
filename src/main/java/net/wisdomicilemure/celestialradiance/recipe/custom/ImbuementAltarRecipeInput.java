package net.wisdomicilemure.celestialradiance.recipe.custom;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

public record ImbuementAltarRecipeInput(ItemStack imbuement_base, ItemStack imbuement_material) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return switch (index){
            case 0 -> imbuement_base;
            case 1 -> imbuement_material;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int size() {
        return 2;
    }
}
