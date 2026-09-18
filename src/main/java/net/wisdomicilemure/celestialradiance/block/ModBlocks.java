package net.wisdomicilemure.celestialradiance.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.block.custom.GildedBlock;
import net.wisdomicilemure.celestialradiance.block.custom.ImbuementAltarBlock;

import java.util.function.Function;

public class ModBlocks {


    public static final Block LOOSE_GRAVEL_BLOCK = registerBlock("loose_gravel_block",
            properties -> new ColoredFallingBlock(new ColorRGBA(-8356741),
                    properties
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.6F)
                            .sound(SoundType.GRAVEL)
            ));
    public static final Block PACKED_GRAVEL_BLOCK = registerBlock("packed_gravel_block",
            properties -> new ColoredFallingBlock(new ColorRGBA(-8356741),
                    properties
                            .mapColor(MapColor.STONE)
                            .instrument(NoteBlockInstrument.SNARE)
                            .strength(0.6F)
                            .sound(SoundType.GRAVEL)
            ));



    public static final Block RESONANT_AMETHYST_BLOCK = registerBlock("resonant_amethyst_block",
            properties -> new Block(
                    properties
                            .mapColor(MapColor.COLOR_PURPLE)
                            .strength(1.25F)
                            .sound(SoundType.AMETHYST)
                            .requiresCorrectToolForDrops()
            ));




    public static final Block IMBUEMENT_ALTAR_BLOCK = registerBlock("imbuement_altar_block",
            properties -> new ImbuementAltarBlock(
                    properties
                            .mapColor(MapColor.GOLD)
                            .strength(2f)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()

            ));


    public static final Block GILDED_LAPIS = registerBlock("gilded_lapis",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_BASIC_PATTERN = registerBlock("gilded_lapis_basic_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_COMPLEX_PATTERN = registerBlock("gilded_lapis_complex_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_EYE_PATTERN = registerBlock("gilded_lapis_eye_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));


    public static final Block GILDED_LAPIS_DIAMOND_PATTERN = registerBlock("gilded_lapis_diamond_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_DOUBLE_STRIPE_PATTERN = registerBlock("gilded_lapis_double_stripe_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_STRIPE_PATTERN = registerBlock("gilded_lapis_stripe_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_SQUARE_ENDS_PATTERN = registerBlock("gilded_lapis_square_ends_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_V_PATTERN = registerBlock("gilded_lapis_v_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_X_PATTERN = registerBlock("gilded_lapis_x_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_Y_PATTERN = registerBlock("gilded_lapis_y_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));


    public static final Block GILDED_SMOOTH_SANDSTONE = registerBlock("gilded_smooth_sandstone",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_BASIC_PATTERN = registerBlock("gilded_smooth_sandstone_basic_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN = registerBlock("gilded_smooth_sandstone_complex_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_EYE_PATTERN = registerBlock("gilded_smooth_sandstone_eye_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));

    public static final Block GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN = registerBlock("gilded_smooth_sandstone_diamond_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN = registerBlock("gilded_smooth_sandstone_double_stripe_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN = registerBlock("gilded_smooth_sandstone_stripe_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN = registerBlock("gilded_smooth_sandstone_square_ends_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_V_PATTERN = registerBlock("gilded_smooth_sandstone_v_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_X_PATTERN = registerBlock("gilded_smooth_sandstone_x_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_Y_PATTERN = registerBlock("gilded_smooth_sandstone_y_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));



    public static final Block GILDED_RED_SMOOTH_SANDSTONE = registerBlock("gilded_red_smooth_sandstone",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_BASIC_PATTERN = registerBlock("gilded_red_smooth_sandstone_basic_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_COMPLEX_PATTERN = registerBlock("gilded_red_smooth_sandstone_complex_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_EYE_PATTERN = registerBlock("gilded_red_smooth_sandstone_eye_pattern",
            properties -> new RotatedPillarBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));


    public static final Block GILDED_RED_SMOOTH_SANDSTONE_DIAMOND_PATTERN = registerBlock("gilded_red_smooth_sandstone_diamond_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN = registerBlock("gilded_red_smooth_sandstone_double_stripe_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_STRIPE_PATTERN = registerBlock("gilded_red_smooth_sandstone_stripe_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN = registerBlock("gilded_red_smooth_sandstone_square_ends_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_V_PATTERN = registerBlock("gilded_red_smooth_sandstone_v_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_X_PATTERN = registerBlock("gilded_red_smooth_sandstone_x_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_Y_PATTERN = registerBlock("gilded_red_smooth_sandstone_y_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));



//Gilded Wing Patterns

    public static final Block GILDED_LAPIS_WING_PATTERN = registerBlock("gilded_lapis_wing_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_LAPIS_WING_CENTER_PATTERN = registerBlock("gilded_lapis_wing_center_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.LAPIS)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));


    public static final Block GILDED_SMOOTH_SANDSTONE_WING_PATTERN = registerBlock("gilded_smooth_sandstone_wing_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN = registerBlock("gilded_smooth_sandstone_wing_center_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.SAND)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));


    public static final Block GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN = registerBlock("gilded_red_smooth_sandstone_wing_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));
    public static final Block GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN = registerBlock("gilded_red_smooth_sandstone_wing_center_pattern",
            properties -> new GildedBlock(
                    properties
                            .mapColor(MapColor.COLOR_ORANGE)
                            .strength(3.0F, 3.0F)
                            .sound(SoundType.STONE)
                            .requiresCorrectToolForDrops()
            ));



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(
                        Registries.BLOCK,
                        Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, name))));

        registerBlockItem(name, toRegister);

        return Registry.register(BuiltInRegistries.BLOCK,
                Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, name),
                toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(
                                Registries.ITEM,
                                Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        CelestialRadiance.LOGGER.info("Registering Mod Blocks for " + CelestialRadiance.MOD_ID);

    }
}
