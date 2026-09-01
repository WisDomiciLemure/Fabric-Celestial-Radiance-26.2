package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        GILDED_LAPIS_SET.forEach(this::dropSelf);
        GILDED_SMOOTH_SANDSTONE_SET.forEach(this::dropSelf);
        GRAVEL_SET.forEach(this::dropSelf);

        dropSelf(ModBlocks.RESONANT_AMETHYST_BLOCK);
        dropSelf(ModBlocks.IMBUEMENT_ALTAR_BLOCK);
    }



    private static final List<Block> GILDED_LAPIS_SET = List.of(
            ModBlocks.GILDED_LAPIS_BASIC_PATTERN,
            ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN,
            ModBlocks.GILDED_LAPIS_EYE_PATTERN,
            ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN,
            ModBlocks.GILDED_LAPIS_STRIPE_PATTERN,
            ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN,
            ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN,
            ModBlocks.GILDED_LAPIS_V_PATTERN,
            ModBlocks.GILDED_LAPIS_X_PATTERN,
            ModBlocks.GILDED_LAPIS_Y_PATTERN
    );
    private static final List<Block> GILDED_SMOOTH_SANDSTONE_SET = List.of(
            ModBlocks.GILDED_SMOOTH_SANDSTONE_BASIC_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN,
            ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN
    );
    private static final List<Block> GRAVEL_SET = List.of(
            ModBlocks.LOOSE_GRAVEL_BLOCK,
            ModBlocks.PACKED_GRAVEL_BLOCK
    );

    private static final List<Block> TEMPLATE_SET = List.of();


}
