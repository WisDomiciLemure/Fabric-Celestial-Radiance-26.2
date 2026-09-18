package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.datagen.recipe.ImbuementAltarRecipeBuilder;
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




                shaped(RecipeCategory.MISC, ModBlocks.IMBUEMENT_ALTAR_BLOCK)
                        .define('O', Blocks.OBSIDIAN)
                        .define('G', Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE)
                        .define('L', Items.LAPIS_LAZULI)
                        .define('C', Items.COPPER_INGOT)
                        .pattern("LGL")
                        .pattern("COC")
                        .pattern("CCC")
                        .unlockedBy(getHasName(Blocks.OBSIDIAN), has(Blocks.OBSIDIAN))
                        .unlockedBy(getHasName(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE), has(Blocks.HEAVY_WEIGHTED_PRESSURE_PLATE))
                        .unlockedBy(getHasName(Items.LAPIS_LAZULI), has(Items.LAPIS_LAZULI))
                        .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                        .group("imbuing")
                        .save(recipeOutput, "imbuement_table");




                shapeless(RecipeCategory.MISC, ModItems.FLINT_SHARD, 9)
                        .requires(ModBlocks.LOOSE_GRAVEL_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.LOOSE_GRAVEL_BLOCK), has(ModBlocks.LOOSE_GRAVEL_BLOCK))
                        .group("gravel_blocks")
                        .save(recipeOutput, "flint_shard_from_loose_gravel");

                shapeless(RecipeCategory.MISC, ModBlocks.LOOSE_GRAVEL_BLOCK, 1)
                        .requires(ModItems.FLINT_SHARD, 9)
                        .unlockedBy(getHasName(ModItems.FLINT_SHARD), has(ModItems.FLINT_SHARD))
                        .group("gravel_blocks")
                        .save(recipeOutput, "loose_gravel_from_flint_shard");

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PACKED_GRAVEL_BLOCK)
                        .define('L',ModBlocks.LOOSE_GRAVEL_BLOCK)
                        .pattern("LL")
                        .pattern("LL")
                        .unlockedBy(getHasName(ModBlocks.LOOSE_GRAVEL_BLOCK), has(ModBlocks.LOOSE_GRAVEL_BLOCK))
                        .group("gravel_blocks")
                        .save(recipeOutput, "packed_gravel_from_loose_gravel");

                shapeless(RecipeCategory.BUILDING_BLOCKS, Items.GRAVEL, 2)
                        .requires(ModBlocks.PACKED_GRAVEL_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.PACKED_GRAVEL_BLOCK), has(ModBlocks.PACKED_GRAVEL_BLOCK))
                        .group("gravel_blocks")
                        .save(recipeOutput, "gravel_from_packed_gravel");


                //Renewable Flint and Gravel

                /*
                shapeless(RecipeCategory.MISC, Items.FLINT, 2)
                        .requires(Items.COBBLESTONE)
                        .requires(Items.GRAVEL)
                        .unlockedBy(getHasName(Items.COBBLESTONE), has(Items.COBBLESTONE))
                        .unlockedBy(getHasName(Items.GRAVEL), has(Items.GRAVEL))
                        .group("flint_shard")
                        .save(recipeOutput, "flint_from_gravel_and_cobble");
                //Might be too overpowered
                 */

                shapeless(RecipeCategory.MISC, ModItems.FLINT_SHARD, 4)
                        .requires(Items.COBBLESTONE)
                        .requires(Items.FLINT)
                        .unlockedBy(getHasName(Items.COBBLESTONE), has(Items.COBBLESTONE))
                        .unlockedBy(getHasName(Items.FLINT), has(Items.FLINT))
                        .group("flint_shard")
                        .save(recipeOutput, "flint_shard_from_flint_and_cobble");


                shapeless(RecipeCategory.MISC, ModItems.FLINT_SHARD, 6)
                        .requires(Items.FLINT)
                        .requires(Items.FLINT)
                        .unlockedBy(getHasName(Items.FLINT), has(Items.FLINT))
                        .group("flint_shard")
                        .save(recipeOutput, "flint_shard_from_flint");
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
                        .group("imbuing")
                        .save(recipeOutput, "stone_blank");



                shapeless(RecipeCategory.MISC, ModItems.MORTAR_AND_PESTLE, 9)
                        .requires(ModItems.STONE_ROD)
                        .requires(ModItems.STONE_BOWL)
                        .unlockedBy(getHasName(CHISELS), has(CHISELS))
                        .group("stonemasonry")
                        .save(recipeOutput, "mortar_and_pestle");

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


                shaped(RecipeCategory.MISC, ModItems.SOUL_STAFF, 4)
                        .define('Q', ModItems.SOUL_QUARTZ)
                        .define('S', ModItems.STONE_ROD)
                        .define('B', ModItems.BONE_DUST)
                        .pattern(" BQ")
                        .pattern("BSB")
                        .pattern("SB ")
                        .unlockedBy(getHasName(ModItems.SOUL_QUARTZ), has(ModItems.SOUL_QUARTZ))
                        .unlockedBy(getHasName(ModItems.STONE_ROD), has(ModItems.STONE_ROD))
                        .unlockedBy(getHasName(ModItems.BONE_DUST), has(ModItems.BONE_DUST))
                        .group("necromancy")
                        .save(recipeOutput, "soul_staff");





                //Gilding

                shapeless(RecipeCategory.DECORATIONS, ModBlocks.GILDED_LAPIS_BASIC_PATTERN)
                        .requires(Blocks.LAPIS_BLOCK)
                        .requires(Items.GOLD_INGOT)
                        .unlockedBy(getHasName(Blocks.LAPIS_BLOCK), has(Blocks.LAPIS_BLOCK))
                        .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                        .group("gilding")
                        .save(recipeOutput, "gilded_lapis_basic_pattern");


                Block lapis_base = ModBlocks.GILDED_LAPIS;
                Block smooth_sandstone_base = ModBlocks.GILDED_SMOOTH_SANDSTONE;
                Block red_smooth_sandstone_base = ModBlocks.GILDED_RED_SMOOTH_SANDSTONE;
                RecipeCategory rpDeco = RecipeCategory.DECORATIONS;

                ModBlockTagProvider.GILDED_LAPIS_SET.forEach(result -> stonecutterResultFromBase(rpDeco, result, lapis_base));
                ModBlockTagProvider.GILDED_LAPIS_SET.forEach(result -> stonecutterResultFromBase(rpDeco, lapis_base, result));
                ModBlockTagProvider.GILDED_SMOOTH_SANDSTONE_SET.forEach(result -> stonecutterResultFromBase(rpDeco, result, smooth_sandstone_base));
                ModBlockTagProvider.GILDED_SMOOTH_SANDSTONE_SET.forEach(result -> stonecutterResultFromBase(rpDeco, smooth_sandstone_base, result));
                ModBlockTagProvider.GILDED_RED_SMOOTH_SANDSTONE_SET.forEach(result -> stonecutterResultFromBase(rpDeco, result, red_smooth_sandstone_base));
                ModBlockTagProvider.GILDED_RED_SMOOTH_SANDSTONE_SET.forEach(result -> stonecutterResultFromBase(rpDeco, red_smooth_sandstone_base, result));


                /*
                private static final Map<BlockFamily.Variant, RecipeProvider.FamilyStonecutterRecipeProvider> STONECUTTER_RECIPE_BUILDERS = ImmutableMap.<BlockFamily.Variant, RecipeProvider.FamilyStonecutterRecipeProvider>builder()
                        .put(BlockFamily.Variant.SLAB, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 2))
                        .put(BlockFamily.Variant.STAIRS, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.BRICKS, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.WALL, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.DECORATIONS, result, base, 1))
                        .put(BlockFamily.Variant.CHISELED, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.POLISHED, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.CUT, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.TILES, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.PILLAR, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .put(BlockFamily.Variant.COBBLED, (context, result, base) -> context.stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 1))
                        .build();
                 */

                singleImbuement(RecipeCategory.MISC, Items.GOLD_INGOT, ModItems.SUNSTONE, ModItems.RED_GOLD)
                            .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                            .unlockedBy(getHasName(ModItems.SUNSTONE), has(ModItems.SUNSTONE))
                            .save(output, "celestialradiance:red_gold_from_imbuing");
                singleImbuement(RecipeCategory.MISC, Items.QUARTZ, Items.SOUL_SAND, ModItems.SOUL_QUARTZ)
                            .unlockedBy(getHasName(Items.QUARTZ), has(Items.QUARTZ))
                            .unlockedBy(getHasName(Items.SOUL_SAND), has(Items.SOUL_SAND))
                            .save(output, "celestialradiance:soul_quartz_from_imbuing");













            }
        };
    }

    /*
    public ModRecipeBuilder unlockThrough(ItemLike item, ItemLike item) {
        return this;
    }
     */

    /*
    public ShapedRecipeBuilder unlockRequires(ItemLike itemLike) {
        return
    }
     */

    /*public void netheriteSmithing(final Item base, final RecipeCategory category, final Item result) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(base), this.tag(ItemTags.NETHERITE_TOOL_MATERIALS), category, result
                )
                .unlocks("has_netherite_ingot", this.has(ItemTags.NETHERITE_TOOL_MATERIALS))
                .save(this.output, RecipeProvider.getItemName(result) + "_smithing");
    }
     */


    /*
    public void gilding(final Item base, final RecipeCategory category, final Item result) {
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(), Ingredient.of(base), Ingredient.of(Items.GOLD_INGOT), category, result
        )
                .unlocks(getHasName(base), RecipeProvider.has(base))
                .save(output, "m");
        ;

    }
     */

    /*public ShapelessRecipeBuilder gilded(Block baseBlock, RecipeOutput output, final Criterion<?> criterion) {

        return ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, ModBlocks.GILDED_LAPIS_BASIC_PATTERN)
                .requires(baseBlock)
                .requires(Items.GOLD_INGOT)
                .unlockedBy(getHasName(ModBlocks.PACKED_GRAVEL_BLOCK), criterion)
                .group()
                .save(output);
    }

     */

    /*
    public void stonecutterResultFromBase(final RecipeCategory category, final ItemLike result, final Ingredient base, final int count) {
        SingleItemRecipeBuilder.stonecutting(base, category, result, count)
                .unlockedBy(getHasName(base), this.has(base))
                .save(output, getConversionRecipeName(result, base) + "_stonecutting")
                .save(this.output, getConversionRecipeName(result, base) + "_stonecutting");
    }
    public static String getConversionRecipeName(final ItemLike product, final ItemLike material) {
        return getItemName(product) + "_from_" + getItemName(material);
    }

 */



    public ImbuementAltarRecipeBuilder singleImbuement(
            final RecipeCategory recipeCategory,
            final ItemLike imbuementBase, final ItemLike imbuementMaterial,
            final ItemLike imbuementResult, final int count) {

        final List<Ingredient> inputItems = List.of(
                Ingredient.of(imbuementBase), Ingredient.of(imbuementMaterial)
        );
        return ImbuementAltarRecipeBuilder.imbuementAltar(
                recipeCategory,
                inputItems,
                imbuementResult, count
        );
    }
    public ImbuementAltarRecipeBuilder singleImbuement(
            final RecipeCategory recipeCategory,
            final ItemLike imbuementBase, final ItemLike imbuementMaterial,
            final ItemLike imbuementResult) {

        return singleImbuement(recipeCategory, imbuementBase, imbuementMaterial, imbuementResult, 1);
    }


    @Override
    public String getName() {
        return "Celestial Radiance Recipes";
    }
}
