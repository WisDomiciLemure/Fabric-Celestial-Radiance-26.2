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
                        //output.accept(ModItems.RESONANT_COPPER);
                        //output.accept(ModItems.RESONANT_IRON);


                        output.accept(ModItems.FLINT_SHARD);
                        output.accept(ModItems.FLINT_CHISEL);
                        output.accept(ModItems.FLINT_CHISEL_HEAD);

                        output.accept(ModItems.STONE_ROD);
                        output.accept(ModItems.STONE_BOWL);

                        output.accept(ModItems.MORTAR_AND_PESTLE);
                        /*
                        output.accept(ModItems.GRANITE_ROD);
                        output.accept(ModItems.DIORITE_ROD);
                        output.accept(ModItems.ANDESITE_ROD);
                        output.accept(ModItems.DEEPSLATE_ROD);
                        output.accept(ModItems.TUFF_ROD);
                        */

                        output.accept(ModItems.BONE_DUST);


                        //output.accept(ModItems.SOUL_STAFF);


                        //output.accept(ModItems.SPIRIT_WARRIOR_SPAWN_EGG); Spirit Warrior not working

                    }).build());

    public static final CreativeModeTab CELESTIAL_RADIANCE_BLOCK_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "celestial_radiance_blocks"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.RESONANT_AMETHYST_BLOCK))
                    .title(Component.translatable("creativemodetab.celestialradiance.celestial_radiance_blocks"))
                    .displayItems((parameters, output) -> {

                        output.accept(ModBlocks.LOOSE_GRAVEL_BLOCK);
                        output.accept(ModBlocks.PACKED_GRAVEL_BLOCK);

                        output.accept(ModBlocks.RESONANT_AMETHYST_BLOCK);

                        output.accept(ModBlocks.IMBUEMENT_ALTAR_BLOCK);


                        output.accept(ModBlocks.GILDED_LAPIS);

                        output.accept(ModBlocks.GILDED_LAPIS_BASIC_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_COMPLEX_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_EYE_PATTERN);

                        output.accept(ModBlocks.GILDED_LAPIS_DIAMOND_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_DOUBLE_STRIPE_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_STRIPE_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_SQUARE_ENDS_PATTERN);

                        output.accept(ModBlocks.GILDED_LAPIS_V_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_X_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_Y_PATTERN);


                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE);

                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_BASIC_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_COMPLEX_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_EYE_PATTERN);

                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_DIAMOND_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_STRIPE_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN);

                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_V_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_X_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_Y_PATTERN);


                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE);

                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_BASIC_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_COMPLEX_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_EYE_PATTERN);

                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DIAMOND_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_DOUBLE_STRIPE_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_STRIPE_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_SQUARE_ENDS_PATTERN);

                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_V_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_X_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_Y_PATTERN);



                        output.accept(ModBlocks.GILDED_LAPIS_WING_PATTERN);
                        output.accept(ModBlocks.GILDED_LAPIS_WING_CENTER_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_PATTERN);
                        output.accept(ModBlocks.GILDED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_PATTERN);
                        output.accept(ModBlocks.GILDED_RED_SMOOTH_SANDSTONE_WING_CENTER_PATTERN);


                    }).build());


    public static void registerModCreativeModeTabs() {
        CelestialRadiance.LOGGER.info("Registering Mod Creative Mode Tabs for " + CelestialRadiance.MOD_ID);
    }
}
