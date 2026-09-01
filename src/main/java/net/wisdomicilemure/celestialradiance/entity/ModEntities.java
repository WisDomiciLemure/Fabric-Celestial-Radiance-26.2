package net.wisdomicilemure.celestialradiance.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.entity.custom.SpiritWarriorEntity;

public class ModEntities {

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }

    private static ResourceKey<EntityType<?>> createResourceKey(String path) {
        return ResourceKey.create(Registries.ENTITY_TYPE, id(path));
    }

    //Keys
    //public static final ResourceKey<EntityType<?>> SPIRIT_WARRIOR_KEY = createResourceKey("spirit_warrior");


    //Entities

    /*public static final EntityType<SpiritWarriorEntity> SPIRIT_WARRIOR = registerEntity("spirit_warrior",
            EntityType.Builder.of(SpiritWarriorEntity::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .build(SPIRIT_WARRIOR_KEY)
            );

     */





    private static <T extends EntityType, U extends Entity> EntityType<U> registerEntity(String path, T entityBuilder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id(path), entityBuilder);
    }

    public static void registeringModEntities() {
        CelestialRadiance.LOGGER.info("Registering Mod Entities for " + CelestialRadiance.MOD_ID);
    }
}
