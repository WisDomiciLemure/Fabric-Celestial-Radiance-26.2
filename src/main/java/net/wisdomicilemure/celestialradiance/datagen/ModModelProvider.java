package net.wisdomicilemure.celestialradiance.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialCube(ModBlocks.RESONANT_AMETHYST_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.SUNSTONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MOONSTONE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RESONANT_AMETHYST, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.RADIANT_QUARTZ, ModelTemplates.FLAT_ITEM);
        //itemModelGenerators.generateFlatItem(ModItems.SOUL_QUARTZ, ModelTemplates.FLAT_ITEM);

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

        /*
        itemModelGenerators.generateFlatItem(ModItems.STONE_BLANK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.STONE_ROD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRANITE_ROD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIORITE_ROD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ANDESITE_ROD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_ROD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TUFF_ROD, ModelTemplates.FLAT_ITEM);

         */
    }
}
