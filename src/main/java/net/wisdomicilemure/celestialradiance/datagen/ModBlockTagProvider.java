package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.tags.ModTags;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                        ModBlocks.RESONANT_AMETHYST_BLOCK.properties().blockIdOrThrow(),
                        ModBlocks.IMBUEMENT_ALTAR_BLOCK.properties().blockIdOrThrow()
                );
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(




                )
                .addTag(ModTags.Blocks.GILDED_LAPIS)
                .addTag(ModTags.Blocks.GILDED_SMOOTH_SANDSTONE)
                .addTag(ModTags.Blocks.GILDED_RED_SMOOTH_SANDSTONE)
                .addTag(ModTags.Blocks.GILDED_WINGS)
                .addTag(ModTags.Blocks.GILDED_WING_PATTERN)
                .addTag(ModTags.Blocks.GILDED_WING_CENTER_PATTERN)
        ;

        tag(BlockTags.CRYSTAL_SOUND_BLOCKS)
                .add(
                        ModBlocks.RESONANT_AMETHYST_BLOCK.properties().blockIdOrThrow()
                );



        tag(ModTags.Blocks.GILDED_LAPIS)
                .add(
                        ModBlocks.GILDED_LAPIS.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_BASIC_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_EYE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_STRIPE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_V_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_X_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_Y_PATTERN.properties().blockIdOrThrow()
                );
        tag(ModTags.Blocks.GILDED_SMOOTH_SANDSTONE)
                .add(
                        ModBlocks.GILDED_SMOOTH_SANDSTONE.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN.properties().blockIdOrThrow()
                );
        tag(ModTags.Blocks.GILDED_RED_SMOOTH_SANDSTONE)
                .add(
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_BASIC_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_COMPLEX_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_EYE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DIAMOND_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_STRIPE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_V_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_X_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_Y_PATTERN.properties().blockIdOrThrow()
                );
        tag(ModTags.Blocks.GILDED_WINGS)
                .add(
                        ModBlocks.GILDED_LAPIS_WING_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.properties().blockIdOrThrow()
                );
        tag(ModTags.Blocks.GILDED_WING_PATTERN)
                .add(
                        ModBlocks.GILDED_LAPIS_WING_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN.properties().blockIdOrThrow()
                );
        tag(ModTags.Blocks.GILDED_WING_CENTER_PATTERN)
                .add(
                        ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.properties().blockIdOrThrow(),
                        ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.properties().blockIdOrThrow()
                );
    }


    public static final List<Block> GILDED_LAPIS_SET = List.of(
            ModBlocks.GILDED_LAPIS_BASIC_PATTERN,
            ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN,
            ModBlocks.GILDED_LAPIS_EYE_PATTERN,
            ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN,
            ModBlocks.GILDED_LAPIS_STRIPE_PATTERN,
            ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN,
            ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN,
            ModBlocks.GILDED_LAPIS_V_PATTERN,
            ModBlocks.GILDED_LAPIS_X_PATTERN,
            ModBlocks.GILDED_LAPIS_Y_PATTERN,
            ModBlocks.GILDED_LAPIS_WING_PATTERN,
            ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN
    );
    public static final List<Block> GILDED_SMOOTH_SANDSTONE_SET = List.of(
            ModBlocks.GILDED_SMOOTH_SANDSTONE_BASIC_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN
            );
    public static final List<Block> GILDED_RED_SMOOTH_SANDSTONE_SET = List.of(
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_BASIC_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_COMPLEX_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_EYE_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DIAMOND_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_STRIPE_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_V_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_X_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_Y_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN,
            ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN
    );
}
