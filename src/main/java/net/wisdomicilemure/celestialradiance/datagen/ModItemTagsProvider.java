package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.item.ModItems;
import net.wisdomicilemure.celestialradiance.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.CAN_CHISEL)
                .add(BlockItemIds.STONE.item())
                .add(BlockItemIds.ANDESITE.item())
                .add(BlockItemIds.DIORITE.item())
                .add(BlockItemIds.GRANITE.item())
                .add(BlockItemIds.DEEPSLATE.item())
                .add(BlockItemIds.TUFF.item())
        ;
        tag(ModTags.Items.CAN_PESTLE)
                .add(BlockItemIds.STONE.item())
                .add(BlockItemIds.ANDESITE.item())
                .add(BlockItemIds.DIORITE.item())
                .add(BlockItemIds.GRANITE.item())
                .add(BlockItemIds.DEEPSLATE.item())
                .add(BlockItemIds.TUFF.item())

                .add(BlockItemIds.GRAVEL.item())
        ;

        tag(ModTags.Items.CHISELS)
                .add(ModItems.getRK(ModItems.FLINT_CHISEL))
        ;

        tag(ModTags.Items.GILDED_LAPIS_ITEM)
                .add(
                        ModItems.getRK(ModBlocks.GILDED_LAPIS.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_BASIC_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_EYE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_STRIPE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_V_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_X_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_Y_PATTERN.asItem())
                );
        tag(ModTags.Items.GILDED_SMOOTH_SANDSTONE_ITEM)
                .add(
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN.asItem())
                );
        tag(ModTags.Items.GILDED_RED_SMOOTH_SANDSTONE_ITEM)
                .add(
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_BASIC_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_COMPLEX_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_EYE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DIAMOND_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_STRIPE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_V_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_X_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_Y_PATTERN.asItem())
                );
        tag(ModTags.Items.GILDED_WINGS_ITEM)
                .add(
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_WING_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.asItem())
                );
        tag(ModTags.Items.GILDED_WING_PATTERN_ITEM)
                .add(
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_WING_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN.asItem())
                );
        tag(ModTags.Items.GILDED_WING_CENTER_PATTERN_ITEM)
                .add(
                        ModItems.getRK(ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.asItem()),
                        ModItems.getRK(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN.asItem())
                );

    }
}
