package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.item.ModItems;

import static net.minecraft.client.data.models.BlockModelGenerators.*;
import static net.minecraft.client.data.models.model.TextureMapping.getBlockTexture;
import static net.minecraft.data.recipes.RecipeProvider.getItemName;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    private static final PropertyDispatch<VariantMutator> ROTATION_HORIZONTAL_FACING = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
            .select(Direction.EAST, BlockModelGenerators.Y_ROT_90)
            .select(Direction.SOUTH, BlockModelGenerators.Y_ROT_180)
            .select(Direction.WEST, BlockModelGenerators.Y_ROT_270)
            .select(Direction.NORTH, BlockModelGenerators.NOP);

    public static final PropertyDispatch<VariantMutator> MOD_ROTATION_FACING = PropertyDispatch.modify(BlockStateProperties.FACING)
            .select(Direction.DOWN, X_ROT_180)
            .select(Direction.UP, NOP)
            .select(Direction.NORTH, X_ROT_90)
            .select(Direction.SOUTH, X_ROT_90.then(Y_ROT_180))
            .select(Direction.WEST, X_ROT_90.then(Y_ROT_270))
            .select(Direction.EAST, X_ROT_90.then(Y_ROT_90));


    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createTrivialCube(ModBlocks.RESONANT_AMETHYST_BLOCK);

        blockModelGenerators.createTrivialCube(ModBlocks.LOOSE_GRAVEL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.PACKED_GRAVEL_BLOCK);

        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.IMBUEMENT_ALTAR_BLOCK);





        createSimpleGilded(ModBlocks.GILDED_LAPIS_BASIC_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_LAPIS_EYE_PATTERN, blockModelGenerators);

        createGildedDiffTopAndBottom("lapis",
                PLUS_END, CORNER_STRIPE_END, Y_PATTERN,
                ModBlocks.GILDED_LAPIS_Y_PATTERN, blockModelGenerators);
        createGildedDiffTopAndBottom("lapis",
                CORNER_END, CORNER_STRIPE_END, V_PATTERN,
                ModBlocks.GILDED_LAPIS_V_PATTERN, blockModelGenerators);

        createGildedSameTopAndBottom("lapis",
                PLUS_END, STRIPE,
                ModBlocks.GILDED_LAPIS_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("lapis",
                CORNER_STRIPE_END, DOUBLE_STRIPE,
                ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("lapis",
                PLUS_END, DIAMOND,
                ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("lapis",
                CORNER_STRIPE_END, SQUARE_ENDS,
                ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("lapis",
                GRID_END, X_PATTERN,
                ModBlocks.GILDED_LAPIS_X_PATTERN, blockModelGenerators);


        createSimpleGilded(ModBlocks.GILDED_SMOOTH_SANDSTONE_BASIC_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN, blockModelGenerators);

        createGildedDiffTopAndBottom("smooth_sandstone",
                PLUS_END, CORNER_STRIPE_END, Y_PATTERN,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN, blockModelGenerators);
        createGildedDiffTopAndBottom("smooth_sandstone",
                CORNER_END, CORNER_STRIPE_END, V_PATTERN,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN, blockModelGenerators);

        createGildedSameTopAndBottom("smooth_sandstone",
                PLUS_END, STRIPE,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("smooth_sandstone",
                CORNER_STRIPE_END, DOUBLE_STRIPE,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("smooth_sandstone",
                PLUS_END, DIAMOND,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("smooth_sandstone",
                CORNER_STRIPE_END, SQUARE_ENDS,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom("smooth_sandstone",
                GRID_END, X_PATTERN,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN, blockModelGenerators);

    }



    public void createSimpleGilded(Block block, BlockModelGenerators blockModelGenerators) {
        TextureMapping textures = TextureMapping
                .column(
                        getBlockTexture(block, "_side"),
                        getBlockTexture(block, "_top")
                );
        MultiVariant model = plainVariant(ModelTemplates.CUBE_COLUMN
                .create(block, textures, blockModelGenerators.modelOutput));

        creatingGilded(block);

        blockModelGenerators.blockStateOutput.accept(
                createAxisAlignedPillarBlock(block, model)
        );
    }
    public static final String DIAMOND = "_diamond_pattern";
    public static final String DOUBLE_STRIPE = "_double_stripe_pattern";
    public static final String STRIPE = "_stripe_pattern";
    public static final String SQUARE_ENDS = "_square_ends_pattern";
    public static final String V_PATTERN = "_v_pattern";
    public static final String X_PATTERN = "_x_pattern";
    public static final String Y_PATTERN = "_y_pattern";
    public static final String CORNER_END = "_ends_corner_pattern";
    public static final String CORNER_STRIPE_END = "_ends_corner_stripe_pattern";
    public static final String GRID_END = "_ends_grid_pattern";
    public static final String PLUS_END = "_ends_plus_pattern";
    public final void createGildedSameTopAndBottom(
            String gildedBlock,
            String topAndBottomTexture,
            String sideTexture,
            Block result, BlockModelGenerators blockModelGenerators) {
        createGildedDiffTopAndBottom(gildedBlock, topAndBottomTexture, topAndBottomTexture,
                sideTexture, result, blockModelGenerators);
    }

    public final void createGildedDiffTopAndBottom(
            String gildedBlock,
            String topTexture,
            String bottomTexture,
            String sideTexture,
            Block result, BlockModelGenerators blockModelGenerators) {
        TextureMapping textures = gildedDiffTopAndBottom(
                gildedBlock,
                topTexture,
                bottomTexture,
                sideTexture
        );
        MultiVariant model = plainVariant(ModelTemplates.CUBE_BOTTOM_TOP
                .create(result, textures, blockModelGenerators.modelOutput));

        creatingGilded("Lapis");

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(result, model)
                        .with(MOD_ROTATION_FACING)

        );
        CelestialRadiance.LOGGER.info("Block Model Generated");

    }
    public static TextureMapping gildedSameTopAndBottom(
            String gildedBlock,
            String topAndBottomTexture,
            String sideTexture
    ) {
        return gildedDiffTopAndBottom(gildedBlock, topAndBottomTexture, topAndBottomTexture, sideTexture);
    }
    public static TextureMapping gildedDiffTopAndBottom(
            String gildedBlock,
            String topTexture,
            String bottomTexture,
            String sideTexture
    ) {
        String prefix = "gilded_";
        return new TextureMapping()
                .put(TextureSlot.TOP, newMaterial(prefix + gildedBlock + topTexture))
                .put(TextureSlot.BOTTOM, newMaterial(prefix + gildedBlock + bottomTexture))
                .put(TextureSlot.SIDE, newMaterial(prefix + gildedBlock + sideTexture))
                ;
    }
    private static Material newMaterial(String path) {
        return new Material(id("block/" + path));
    }
    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }




    public static void creatingGilded(ItemLike block) {
        CelestialRadiance.LOGGER.info("Creating Gilded Block " + getItemName(block));
    }
    public static void creatingGilded(String block) {
        CelestialRadiance.LOGGER.info("Creating other Gilded " + block + " Blocks");
    }


    /*
    private void generateModBlockStateModels(ModBlockModelGenerators modBlockModelGenerators) {
        modBlockModelGenerators.create
    }
     */


    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.SUNSTONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MOONSTONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RESONANT_AMETHYST, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RADIANT_QUARTZ, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOUL_QUARTZ, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.SILVER, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.RED_GOLD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOLAR_GOLD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLUE_SILVER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LUNAR_SILVER, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.RESONANT_COPPER, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.RESONANT_IRON, ModelTemplates.FLAT_ITEM);



        itemModelGenerators.generateFlatItem(ModItems.FLINT_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLINT_CHISEL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLINT_CHISEL_HEAD, ModelTemplates.FLAT_ITEM);


        //itemModelGenerators.generateFlatItem(ModItems.STONEMASONS_CHISEL, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.STONEMASONS_CHISEL_, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.STONEMASONS_CHISEL_HEAD, ModelTemplates.FLAT_ITEM);


        itemModelGenerators.generateFlatItem(ModItems.STONE_BOWL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MORTAR_AND_PESTLE, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.STONE_BLANK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.STONE_ROD, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.GRANITE_ROD, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.DIORITE_ROD, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.ANDESITE_ROD, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_ROD, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.TUFF_ROD, ModelTemplates.FLAT_ITEM);


        itemModelGenerators.generateFlatItem(ModItems.BONE_DUST, ModelTemplates.FLAT_ITEM);


        itemModelGenerators.generateFlatItem(ModItems.SOUL_STAFF, ModelTemplates.FLAT_ITEM);


        //itemModelGenerators.generateFlatItem(ModItems.SPIRIT_WARRIOR_SPAWN_EGG, ModelTemplates.FLAT_ITEM);


    }
}
