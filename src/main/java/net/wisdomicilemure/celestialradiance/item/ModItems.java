package net.wisdomicilemure.celestialradiance.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;

import java.util.function.Function;

public class ModItems {

    public static final Item SUNSTONE = registerItem("sunstone", Item::new);
    public static final Item MOONSTONE = registerItem("moonstone", Item::new);
    public static final Item RESONANT_AMETHYST = registerItem("resonant_amethyst", Item::new);
    public static final Item RADIANT_QUARTZ = registerItem("radiant_quartz", Item::new);
    public static final Item SOUL_QUARTZ = registerItem("soul_quartz", Item::new);

    public static final Item RED_GOLD = registerItem("red_gold", Item::new);
    public static final Item SOLAR_GOLD = registerItem("solar_gold", Item::new);
    public static final Item BLUE_SILVER = registerItem("blue_silver", Item::new);
    public static final Item LUNAR_SILVER = registerItem("lunar_silver", Item::new);
    public static final Item RESONANT_COPPER = registerItem("resonant_copper", Item::new);
    public static final Item RESONANT_IRON = registerItem("resonant_iron", Item::new);


    //public static final Item STONE_ROD = registerItem("stone_rod", Item::new);






    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(
                        CelestialRadiance.MOD_ID, name),
                function.apply(new Item.Properties()
                        .setId(ResourceKey.create(
                                Registries.ITEM,
                                Identifier.fromNamespaceAndPath(
                                        CelestialRadiance.MOD_ID, name)
                                )
                        )
                )
        );
    }

    public static void registerModItems() {
        CelestialRadiance.LOGGER.info("Registering Mod Items for " + CelestialRadiance.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(fabricCreativeModeTabOutput -> {
            fabricCreativeModeTabOutput.accept(SUNSTONE);
            fabricCreativeModeTabOutput.accept(MOONSTONE);
            fabricCreativeModeTabOutput.accept(RESONANT_AMETHYST);
            fabricCreativeModeTabOutput.accept(RADIANT_QUARTZ);
            fabricCreativeModeTabOutput.accept(SOUL_QUARTZ);

            fabricCreativeModeTabOutput.accept(RED_GOLD);
            fabricCreativeModeTabOutput.accept(SOLAR_GOLD);
            fabricCreativeModeTabOutput.accept(BLUE_SILVER);
            fabricCreativeModeTabOutput.accept(LUNAR_SILVER);
            fabricCreativeModeTabOutput.accept(RESONANT_COPPER);
            fabricCreativeModeTabOutput.accept(RESONANT_IRON);
        });
    }
}
