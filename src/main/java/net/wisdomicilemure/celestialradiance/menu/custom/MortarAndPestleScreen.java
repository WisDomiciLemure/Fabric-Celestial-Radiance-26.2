package net.wisdomicilemure.celestialradiance.menu.custom;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class MortarAndPestleScreen extends AbstractContainerScreen<MortarAndPestleMenu> {
    private static final int GUI_WIDTH = 0;
    private static final int GUI_HEIGHT = 0;


    public MortarAndPestleScreen(MortarAndPestleMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title,
                0 + GUI_WIDTH, 0 + GUI_HEIGHT);
    }

    @Override
    protected void init() {
        super.init();

        this.inventoryLabelY = this.imageHeight - 94;
        this.titleLabelY = 5;
    }
}
