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
import net.minecraft.core.FrontAndTop;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.item.ModItems;
import org.jetbrains.annotations.Nullable;

import java.util.List;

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

    public static VariantMutator applyRotation(final FrontAndTop orientation) {
        return switch (orientation) {
            case DOWN_NORTH -> X_ROT_90;
            case DOWN_SOUTH -> X_ROT_90.then(Y_ROT_180);
            case DOWN_WEST -> X_ROT_90.then(Y_ROT_270);
            case DOWN_EAST -> X_ROT_90.then(Y_ROT_90);
            case UP_NORTH -> X_ROT_270.then(Y_ROT_180);
            case UP_SOUTH -> X_ROT_270;
            case UP_WEST -> X_ROT_270.then(Y_ROT_90);
            case UP_EAST -> X_ROT_270.then(Y_ROT_270);
            case NORTH_UP -> NOP;
            case SOUTH_UP -> Y_ROT_180;
            case WEST_UP -> Y_ROT_270;
            case EAST_UP -> Y_ROT_90;
        };
    }


    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

        blockModelGenerators.createTrivialCube(ModBlocks.RESONANT_AMETHYST_BLOCK);

        blockModelGenerators.createTrivialCube(ModBlocks.LOOSE_GRAVEL_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.PACKED_GRAVEL_BLOCK);

        blockModelGenerators.createNonTemplateModelBlock(ModBlocks.IMBUEMENT_ALTAR_BLOCK);



        blockModelGenerators.createTrivialCube(ModBlocks.GILDED_LAPIS);

        createSimpleGilded(ModBlocks.GILDED_LAPIS_BASIC_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_LAPIS_EYE_PATTERN, blockModelGenerators);

        createGildedDiffTopAndBottom(LAPIS,
                PLUS_END, CORNER_STRIPE_END, Y_PATTERN,
                ModBlocks.GILDED_LAPIS_Y_PATTERN, blockModelGenerators);
        createGildedDiffTopAndBottom(LAPIS,
                CORNER_END, CORNER_STRIPE_END, V_PATTERN,
                ModBlocks.GILDED_LAPIS_V_PATTERN, blockModelGenerators);

        createGildedSameTopAndBottom(LAPIS,
                PLUS_END, STRIPE,
                ModBlocks.GILDED_LAPIS_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(LAPIS,
                CORNER_STRIPE_END, DOUBLE_STRIPE,
                ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(LAPIS,
                PLUS_END, DIAMOND,
                ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(LAPIS,
                CORNER_STRIPE_END, SQUARE_ENDS,
                ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(LAPIS,
                GRID_END, X_PATTERN,
                ModBlocks.GILDED_LAPIS_X_PATTERN, blockModelGenerators);



        blockModelGenerators.createTrivialCube(ModBlocks.GILDED_SMOOTH_SANDSTONE);

        createSimpleGilded(ModBlocks.GILDED_SMOOTH_SANDSTONE_BASIC_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN, blockModelGenerators);

        createGildedDiffTopAndBottom(SMOOTH_SANDSTONE,
                PLUS_END, CORNER_STRIPE_END, Y_PATTERN,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN, blockModelGenerators);
        createGildedDiffTopAndBottom(SMOOTH_SANDSTONE,
                CORNER_END, CORNER_STRIPE_END, V_PATTERN,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN, blockModelGenerators);

        createGildedSameTopAndBottom(SMOOTH_SANDSTONE,
                PLUS_END, STRIPE,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(SMOOTH_SANDSTONE,
                CORNER_STRIPE_END, DOUBLE_STRIPE,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(SMOOTH_SANDSTONE,
                PLUS_END, DIAMOND,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(SMOOTH_SANDSTONE,
                CORNER_STRIPE_END, SQUARE_ENDS,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(SMOOTH_SANDSTONE,
                GRID_END, X_PATTERN,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN, blockModelGenerators);



        blockModelGenerators.createTrivialCube(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE);

        createSimpleGilded(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_BASIC_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_COMPLEX_PATTERN, blockModelGenerators);
        createSimpleGilded(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_EYE_PATTERN, blockModelGenerators);

        createGildedDiffTopAndBottom(RED_SMOOTH_SANDSTONE,
                PLUS_END, CORNER_STRIPE_END, Y_PATTERN,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_Y_PATTERN, blockModelGenerators);
        createGildedDiffTopAndBottom(RED_SMOOTH_SANDSTONE,
                CORNER_END, CORNER_STRIPE_END, V_PATTERN,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_V_PATTERN, blockModelGenerators);

        createGildedSameTopAndBottom(RED_SMOOTH_SANDSTONE,
                PLUS_END, STRIPE,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(RED_SMOOTH_SANDSTONE,
                CORNER_STRIPE_END, DOUBLE_STRIPE,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(RED_SMOOTH_SANDSTONE,
                PLUS_END, DIAMOND,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DIAMOND_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(RED_SMOOTH_SANDSTONE,
                CORNER_STRIPE_END, SQUARE_ENDS,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN, blockModelGenerators);
        createGildedSameTopAndBottom(RED_SMOOTH_SANDSTONE,
                GRID_END, X_PATTERN,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_X_PATTERN, blockModelGenerators);



        //Wings
        createGildedWingBlock(LAPIS,
                ModBlocks.GILDED_LAPIS_WING_PATTERN, blockModelGenerators);
        log("Did GILDED_LAPIS_WING_PATTERN");
        createGildedWingCenterBlock(LAPIS,
                ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN, blockModelGenerators);
        log("Did GILDED_LAPIS_WING_CENTER_PATTERN");
        createGildedWingBlock(SMOOTH_SANDSTONE,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN, blockModelGenerators);
        log("Did GILDED_SMOOTH_SANDSTONE_WING_PATTERN");
        createGildedWingCenterBlock(SMOOTH_SANDSTONE,
                ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN, blockModelGenerators);
        log("Did GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN");
        createGildedWingBlock(RED_SMOOTH_SANDSTONE,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN, blockModelGenerators);
        log("Did GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN");
        createGildedWingCenterBlock(RED_SMOOTH_SANDSTONE,
                ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN, blockModelGenerators);
        log("Did GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN");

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
    public enum GildedTextureTypes{
        DIAMOND("_diamond_pattern"),
        DOUBLE_STRIPE("_double_stripe_pattern"),
        STRIPE("_stripe_pattern"),
        SQUARE_ENDS("_square_ends_pattern"),
        V_PATTERN("_v_pattern"),
        X_PATTERN("_x_pattern"),
        Y_PATTERN("_y_pattern"),
        CORNER_END("_ends_corner_pattern"),
        CORNER_STRIPE_END("_ends_corner_stripe_pattern"),
        GRID_END("_ends_grid_pattern"),
        PLUS_END("_ends_plus_pattern"),

        WING("_wing"),
        WING_CENTER("_wing_center"),

        UP("_up"),
        DOWN("_down"),
        NORTH("_north"),
        EAST("_east"),
        SOUTH("_south"),
        WEST("_west"),

        EAST_OR_SOUTH("_east_or_south"),
        WEST_OR_NORTH("_west_or_north");


        private final String type;
        GildedTextureTypes(String name) {
            this.type = name;
        }
        public String type() {
            return this.type;
        }
    }
    public static final String LAPIS = "lapis";
    public static final String SMOOTH_SANDSTONE = "smooth_sandstone";
    public static final String RED_SMOOTH_SANDSTONE = "red_smooth_sandstone";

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

    public static final String WING = "_wing_pattern";
    public static final String WING_CENTER = "_wing_center_pattern";

    public static final String UP = "_up";
    public static final String TOP = UP;
    public static final String DOWN = "_down";
    public static final String BOTTOM = DOWN;
    public static final String NORTH = "_north";
    public static final String EAST = "_east";
    public static final String SOUTH = "_south";
    public static final String WEST = "_west";

    public static final String EAST_OR_SOUTH = "_east_or_south";
    public static final String WEST_OR_NORTH = "_west_or_north";
    public final void createGildedSameTopAndBottom(
            String gildedBlock,
            String topAndBottomTexture, String sideTexture,
            Block result, BlockModelGenerators blockModelGenerators) {
        createGildedDiffTopAndBottom(gildedBlock, topAndBottomTexture, topAndBottomTexture,
                sideTexture, result, blockModelGenerators);
    }

    public final void createGildedDiffTopAndBottom(
            String gildedBlock,
            String topTexture, String bottomTexture, String sideTexture,
            Block result, BlockModelGenerators blockModelGenerators) {

        List<String> list = List.of("From createGildedWingBlock",
                gildedBlock,
                topTexture, bottomTexture, sideTexture
        );
        list.forEach(ModModelProvider::log);


        TextureMapping textures = gildedDiffTopAndBottom(
                gildedBlock,
                topTexture,
                bottomTexture,
                sideTexture
        );

        MultiVariant model = plainVariant(ModelTemplates.CUBE_BOTTOM_TOP
                .create(result, textures, blockModelGenerators.modelOutput));

        creatingGilded("");

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(result, model)
                        .with(MOD_ROTATION_FACING)
        );

        CelestialRadiance.LOGGER.info(gildedBlock + " Block Model Generated from "
                + gildedBlock + topTexture + ", "
                + gildedBlock + bottomTexture + ", "
                + gildedBlock + sideTexture
                );
    }
    public static TextureMapping gildedSameTopAndBottom(
            String gildedBlock,
            String topAndBottomTexture, String sideTexture
    ) {
        return gildedDiffTopAndBottom(gildedBlock, topAndBottomTexture, topAndBottomTexture, sideTexture);
    }
    public static TextureMapping gildedDiffTopAndBottom(
            String gildedBlock,
            String topTexture, String bottomTexture, String sideTexture
    ) {
        String
                prefix = "gilded_",
                top = prefix + gildedBlock + topTexture,
                bottom = prefix + gildedBlock + bottomTexture,
                side = prefix + gildedBlock + sideTexture
                ;

        List<String> list = List.of(
                top, bottom, side
        );
        list.forEach(ModModelProvider::log);

        return new TextureMapping()
                .put(TextureSlot.TOP, newMaterial(top))
                .put(TextureSlot.BOTTOM, newMaterial(bottom))
                .put(TextureSlot.SIDE, newMaterial(side))
                ;
    }


    public static void createGildedWingBlock(
            String blockToBeGilded,
            Block result, BlockModelGenerators blockModelGenerators) {

        String
                topTexture, bottomTexture, eastTexture,
                westTexture, northTexture, southTexture,
                wingBlockType = WING_CENTER
                        ;

            topTexture = WING+UP;
            bottomTexture = WING+BOTTOM;
            eastTexture = WING+EAST;
            westTexture = WING+WEST;
            northTexture = WING+NORTH;
            southTexture = WING+SOUTH;

        List<String> list = List.of("From createGildedWingBlock",
                topTexture, bottomTexture, eastTexture,
                westTexture, northTexture, southTexture
        );
        list.forEach(ModModelProvider::log);

        TextureMapping textures = gildedDiffAllSides(
                blockToBeGilded,
                topTexture, bottomTexture,
                eastTexture, westTexture,
                northTexture, southTexture
        );

        MultiVariant model = plainVariant(ModelTemplates.CUBE_DIRECTIONAL
                .create(result, textures, blockModelGenerators.modelOutput));

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(result, model)
                        //.with(PropertyDispatch.modify(BlockStateProperties.ORIENTATION).generate(ModModelProvider::applyRotation))
                        .with(MOD_ROTATION_FACING)
        );



        //createGildedDiffAllSides( blockToBeGilded, wingBlockType,    topTexture, bottomTexture,    eastTexture, westTexture,    northTexture, southTexture,    result, blockModelGenerators);

    }
    public static void createGildedWingCenterBlock(
            String blockToBeGilded,
            Block result, BlockModelGenerators blockModelGenerators) {

        String
                topTexture, bottomTexture, eastTexture,
                westTexture, northTexture, southTexture,
                wingBlockType = WING_CENTER
                        ;

        topTexture = WING_CENTER+UP;
        bottomTexture = WING_CENTER+BOTTOM;
        eastTexture = WING_CENTER+EAST_OR_SOUTH;
        westTexture = WING_CENTER+WEST_OR_NORTH;
        northTexture = WING_CENTER+WEST_OR_NORTH;
        southTexture = WING_CENTER+EAST_OR_SOUTH;

        List<String> list = List.of("From createGildedWingCenterBlock",
                topTexture, bottomTexture, eastTexture,
                westTexture, northTexture, southTexture
                );
        list.forEach(ModModelProvider::log);


        TextureMapping textures = gildedDiffAllSides(
                blockToBeGilded,
                topTexture, bottomTexture,
                eastTexture, westTexture,
                northTexture, southTexture
        );

        MultiVariant model = plainVariant(ModelTemplates.CUBE_DIRECTIONAL
                .create(result, textures, blockModelGenerators.modelOutput));

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(result, model)
                        .with(MOD_ROTATION_FACING)
        );



        //createGildedDiffAllSides( blockToBeGilded, wingBlockType,    topTexture, bottomTexture,    eastTexture, westTexture,    northTexture, southTexture,    result, blockModelGenerators);

    }
    public static void createGildedDiffAllSides(
            String blockToBeGilded, String gildedBlockType,
            String topTexture, String bottomTexture, String eastTexture,
            String westTexture, String northTexture, String southTexture,
            Block result, BlockModelGenerators blockModelGenerators) {

        String prefix = "gilded";
        String gildedBlock = //prefix +
                blockToBeGilded;
        TextureMapping textures = gildedDiffAllSides(
                blockToBeGilded,
                topTexture, bottomTexture,
                eastTexture, westTexture,
                northTexture, southTexture
        );

        MultiVariant model = plainVariant(ModelTemplates.CUBE_DIRECTIONAL
                .create(result, textures, blockModelGenerators.modelOutput));

        CelestialRadiance.LOGGER.info(gildedBlock + gildedBlockType + " Block Model Generated from "
                + gildedBlock + topTexture + ", "
                + gildedBlock + bottomTexture + ", "
                + gildedBlock + eastTexture + ", "
                + gildedBlock + westTexture + ", "
                + gildedBlock + northTexture + ", "
                + gildedBlock + southTexture
        );

        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(result, model)
                        .with(MOD_ROTATION_FACING)
        );
    }
    public static TextureMapping gildedDiffAllSides(
            String gildedBlock,
            String topTexture, String bottomTexture,
            String eastTexture, String westTexture,
            String northTexture, String southTexture
    ) {
        String
                prefix = "gilded_",
                top = prefix + gildedBlock + topTexture,
                bottom = prefix + gildedBlock + bottomTexture,
                east = prefix + gildedBlock + eastTexture,
                west = prefix + gildedBlock + westTexture,
                north = prefix + gildedBlock + northTexture,
                south = prefix + gildedBlock + southTexture
                ;

        List<String> list = List.of(
                top, bottom, east,
                west, north, south
        );
        list.forEach(ModModelProvider::log);


        return new TextureMapping()
                .put(TextureSlot.PARTICLE, newMaterial(top))
                .put(TextureSlot.UP, newMaterial(top))
                .put(TextureSlot.DOWN, newMaterial(bottom))
                .put(TextureSlot.EAST, newMaterial(east))
                .put(TextureSlot.WEST, newMaterial(west))
                .put(TextureSlot.NORTH, newMaterial(north))
                .put(TextureSlot.SOUTH, newMaterial(south))
                ;
    }

    private static Material newMaterial(String path) {
        return new Material(id("block/" + path));
    }
    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }



    public static void log(String log) {
        CelestialRadiance.LOGGER.info(log);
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
