package net.wisdomicilemure.celestialradiance.item;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.entity.ModEntities;

import java.util.function.Function;

public class ModItems {

    public static final Item SUNSTONE = registerItem("sunstone", Item::new);
    public static final Item MOONSTONE = registerItem("moonstone", Item::new);
    public static final Item RESONANT_AMETHYST = registerItem("resonant_amethyst", Item::new);
    public static final Item RADIANT_QUARTZ = registerItem("radiant_quartz", Item::new);
    public static final Item SOUL_QUARTZ = registerItem("soul_quartz", Item::new);

    public static final Item SILVER = registerItem("silver", Item::new);

    public static final Item RED_GOLD = registerItem("red_gold", Item::new);
    public static final Item SOLAR_GOLD = registerItem("solar_gold",
            properties -> {
        return new Item(
                properties.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
        );
    });
    public static final Item BLUE_SILVER = registerItem("blue_silver", Item::new);
    public static final Item LUNAR_SILVER = registerItem("lunar_silver", properties -> {
        return new Item(
                properties.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
        );
    });
    public static final Item RESONANT_COPPER = registerItem("resonant_copper", Item::new);
    public static final Item RESONANT_IRON = registerItem("resonant_iron", Item::new);


    /*
        public static final Item STONEMASONS_CHISEL_HEAD = registerItem("stonemasons_chisel_head", Item::new);
        public static final Item STONEMASONS_CHISEL = registerItem("stonemasons_chisel",
            properties -> {
                return new Item(
                        properties
                                .stacksTo(1)
                                //.craftRemainder(ModItems.STONEMASONS_CHISEL_)
                );
            });

     */
    public static final Item FLINT_SHARD = registerItem("flint_shard", Item::new);
    public static final Item FLINT_CHISEL_HEAD = registerItem("flint_chisel_head", Item::new);
    public static final Item FLINT_CHISEL = registerItem("flint_chisel",
            properties -> {
                return new Item(
                        properties
                                .stacksTo(4)
                                //.craftRemainder(ModItems.STONEMASONS_CHISEL_)
                );
            });
    /*public static final Item STONEMASONS_CHISEL_ = registerItem("stonemasons_chisel",
            properties -> {
                return new Item(properties.stacksTo(1).craftRemainder(ModItems.STONEMASONS_CHISEL));
            });

     */

    public static final Item STONE_BLANK = registerItem("stone_blank", Item::new);


    public static final Item STONE_BOWL = registerItem("stone_bowl", Item::new);
    public static final Item STONE_ROD = registerItem("stone_rod", Item::new);

    public static final Item MORTAR_AND_PESTLE = registerItem("mortar_and_pestle", Item::new);

    //public static final Item GRANITE_ROD = registerItem("granite_rod", Item::new);
    //public static final Item DIORITE_ROD = registerItem("diorite_rod", Item::new);
    //public static final Item ANDESITE_ROD = registerItem("andesite_rod", Item::new);
    //public static final Item DEEPSLATE_ROD = registerItem("deepslate_rod", Item::new);
    //public static final Item TUFF_ROD = registerItem("tuff_rod", Item::new);


    public static final Item BONE_DUST = registerItem("bone_dust", Item::new);




    public static final Item SOUL_STAFF = registerItem("soul_staff", Item::new);



    /*public static final Item SPIRIT_WARRIOR_SPAWN_EGG = registerItem("spirit_warrior_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.SPIRIT_WARRIOR))
            );

     */





    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }


    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(
                BuiltInRegistries.ITEM, id(name),
                function.apply(new Item.Properties().setId(ResourceKey.create(
                                Registries.ITEM, id(name)
                                )
                        )
                )
        );
    }


    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }


    public static void registerModItems() {
        CelestialRadiance.LOGGER.info("Registering Mod Items for " + CelestialRadiance.MOD_ID);


    }
}
