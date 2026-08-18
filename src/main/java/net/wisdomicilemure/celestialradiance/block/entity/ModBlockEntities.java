package net.wisdomicilemure.celestialradiance.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.block.ModBlocks;
import net.wisdomicilemure.celestialradiance.block.entity.custom.ImbuementAltarBlockEntity;

public class ModBlockEntities {

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }
    
    //Identifier id = Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID)
            

    public static final BlockEntityType<ImbuementAltarBlockEntity> IMBUEMENT_ALTAR_BLOCK_ENTITY_BE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id("imbuement_altar_be"),
                    FabricBlockEntityTypeBuilder.create(
                            ImbuementAltarBlockEntity::new,
                            ModBlocks.IMBUEMENT_ALTAR_BLOCK)
                            .build()
            );



    public static void registeringModBlockEntities() {
        CelestialRadiance.LOGGER.info("Registering Block Entities for " + CelestialRadiance.MOD_ID);
    }
}
