package net.wisdomicilemure.celestialradiance.menu;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.menu.custom.ImbuementAltarMenu;
import net.wisdomicilemure.celestialradiance.menu.custom.MortarAndPestleMenu;

public class ModMenuTypes {

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, path);
    }


    public static final MenuType<ImbuementAltarMenu> IMBUEMENT_ALTAR_MENU =
            Registry.register(BuiltInRegistries.MENU, id("imbuement_altar_menu"),
                    new ExtendedMenuType<>(ImbuementAltarMenu::new, BlockPos.STREAM_CODEC)
            );

    /*
    public static final MenuType<MortarAndPestleMenu> MORTAR_AND_PESTLE_MENU =
            Registry.register(BuiltInRegistries.MENU, id("mortar_and_pestle_menu"),
                    new ExtendedMenuType<>(MortarAndPestleMenu::new, BlockPos.STREAM_CODEC)
            );

     */


    public static void registerModMenuTypes() {
        CelestialRadiance.LOGGER.info("Registering Mod Menu Types for " + CelestialRadiance.MOD_ID);
    }
}
