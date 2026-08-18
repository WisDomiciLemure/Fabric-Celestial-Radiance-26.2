package net.wisdomicilemure.celestialradiance.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.block.custom.ImbuementAltarBlock;

import java.util.function.Function;

public class ModBlocks {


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
                            .strength(2f)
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
