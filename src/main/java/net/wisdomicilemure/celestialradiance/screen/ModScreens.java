package net.wisdomicilemure.celestialradiance.screen;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;
import net.wisdomicilemure.celestialradiance.menu.ModMenuTypes;
import net.wisdomicilemure.celestialradiance.menu.custom.ImbuementAltarScreen;
import oshi.util.tuples.Pair;

public class ModScreens {


    // Work in progress
    // trying to have a method return two objects so that
    // MenuScreens.register() would take the data
    // This is so I can register screens in this class instead of in the
    // CelestialRadianceClient class


    public static RegisterScreens IMBUEMENT_ALTAR_SCREEN =
            new RegisterScreens<>(ModMenuTypes.IMBUEMENT_ALTAR_MENU, ImbuementAltarScreen::new);


    /*
    public static <A, B> Pair<A,B> registerScreen(RegisterScreens registerScreens) {
        return Pair<registerScreens.menuType, registerScreens.screen>;
    }


     */
    public record RegisterScreens<M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>>(MenuType<? extends M> menuType, MenuScreens.ScreenConstructor<M, U> screen) {}


    public static void registerModScreens() {
        CelestialRadiance.LOGGER.info("Registering Mod Screens for " + CelestialRadiance.MOD_ID);
    }
}
