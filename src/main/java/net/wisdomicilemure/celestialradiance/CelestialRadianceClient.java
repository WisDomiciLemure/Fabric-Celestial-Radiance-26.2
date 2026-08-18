package net.wisdomicilemure.celestialradiance;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.wisdomicilemure.celestialradiance.menu.ModMenuTypes;
import net.wisdomicilemure.celestialradiance.menu.custom.ImbuementAltarScreen;
import net.wisdomicilemure.celestialradiance.screen.ModScreens;

public class CelestialRadianceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {


        MenuScreens.register(ModMenuTypes.IMBUEMENT_ALTAR_MENU, ImbuementAltarScreen::new);


        ModScreens.registerModScreens(); //Work in progress; look in class for more details
    }
}
