package net.wisdomicilemure.celestialradiance.menu.custom;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.wisdomicilemure.celestialradiance.CelestialRadiance;

public class ImbuementAltarScreen extends AbstractContainerScreen<ImbuementAltarMenu> {
    private static final int GUI_WIDTH = 176;
    private static final int GUI_HEIGHT = 237;

    private static final Identifier GUI_TEXTURE =
            Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "textures/gui/imbuement_altar/lefttoright_imbuement_altar_gui2.png");
    private static final Identifier ARROW_TEXTURE =
            Identifier.fromNamespaceAndPath(CelestialRadiance.MOD_ID, "textures/gui/imbuement_altar/lefttoright_imbuement_altar_progress_arrow.png");

    public ImbuementAltarScreen(ImbuementAltarMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title,
                0 + GUI_WIDTH, 0 + GUI_HEIGHT);
    }

    @Override
    protected void init() {
        super.init();

        this.inventoryLabelY = this.imageHeight - 94;
        this.titleLabelY = 5;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED, GUI_TEXTURE, x, y, 0, 0, imageWidth, imageHeight, 256, 256);

        renderProgressArrow(graphics, x, y);
    }

    //For top to bottom, but I couldn't get it to work
    //private static final int ARROW_X_OFFSET = 67;
    //private static final int ARROW_Y_OFFSET = 62;

    //For left to right
    private static final int ARROW_X_OFFSET = 71;
    private static final int ARROW_Y_OFFSET = 60;

    private void renderProgressArrow(GuiGraphicsExtractor guiGraphics, int x, int y) {
        if(menu.isCrafting()) {
            guiGraphics.blit(

                    RenderPipelines.GUI_TEXTURED, ARROW_TEXTURE,

                    x + ARROW_X_OFFSET, y + ARROW_Y_OFFSET,

                    0, 0,
                    menu.getScaledArrowProgress(),

                    41,
                    30, 41
            );
        }
    }
}
