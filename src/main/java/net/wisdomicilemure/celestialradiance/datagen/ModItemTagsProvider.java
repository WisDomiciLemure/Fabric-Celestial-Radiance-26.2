package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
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

    }
}
