package net.wisdomicilemure.celestialradiance.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;

public class ModTags {

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }

    public static class Blocks {

        public static final TagKey<Block> GILDED_LAPIS = createTag("gilded_lapis");
        public static final TagKey<Block> GILDED_SMOOTH_SANDSTONE = createTag("gilded_smooth_sandstone");



        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, id(name));
        }
    }


    public static class Items {

        public static final TagKey<Item> CAN_CHISEL = createTag("can_chisel");
        public static final TagKey<Item> CAN_PESTLE = createTag("can_pestle");
        public static final TagKey<Item> CHISELS = createTag("chisels");



        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, id(name));
        }
    }


}
