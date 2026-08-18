package net.wisdomicilemure.celestialradiance.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.item.ModItems;

public class ModCreativeModeTabs {


    public static final CreativeModeTab CELESTIAL_RADIANCE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "celestial_radiance_items"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.RESONANT_AMETHYST))
                    .title(Component.translatable("creativemodetab.celestialradiance.celestial_radiance_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.SUNSTONE);
                        output.accept(ModItems.MOONSTONE);
                        output.accept(ModItems.RESONANT_AMETHYST);
                        output.accept(ModItems.RADIANT_QUARTZ);
                        output.accept(ModItems.SOUL_QUARTZ);

                        output.accept(ModItems.SILVER);

                        output.accept(ModItems.RED_GOLD);
                        output.accept(ModItems.SOLAR_GOLD);
                        output.accept(ModItems.BLUE_SILVER);
                        output.accept(ModItems.LUNAR_SILVER);
                        output.accept(ModItems.RESONANT_COPPER);
                        output.accept(ModItems.RESONANT_IRON);


                        output.accept(ModItems.FLINT_SHARD);
                        output.accept(ModItems.FLINT_CHISEL);
                        output.accept(ModItems.FLINT_CHISEL_HEAD);

                        output.accept(ModItems.STONE_ROD);
                        /*
                        output.accept(ModItems.GRANITE_ROD);
                        output.accept(ModItems.DIORITE_ROD);
                        output.accept(ModItems.ANDESITE_ROD);
                        output.accept(ModItems.DEEPSLATE_ROD);
                        output.accept(ModItems.TUFF_ROD);
                        */


                    }).build());

    public static final CreativeModeTab CELESTIAL_RADIANCE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "celestial_radiance_blocks"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.RESONANT_AMETHYST_BLOCK))
                    .title(Component.translatable("creativemodetab.celestialradiance.celestial_radiance_blocks"))
                    .displayItems((parameters, output) -> {

                        output.accept(ModBlocks.RESONANT_AMETHYST_BLOCK);

                        output.accept(ModBlocks.IMBUEMENT_ALTAR_BLOCK);


                    }).build());


    public static void registerModCreativeModeTabs() {
        CelestialRadiance.LOGGER.info("Registering Mod Creative Mode Tabs for " + CelestialRadiance.MOD_ID);
    }
}
