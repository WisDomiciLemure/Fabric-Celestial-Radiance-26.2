package net.wisdomicilemure.celestialradiance.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.wisdomicilemure.celestialradiance.menu.custom.MortarAndPestleMenu;
import org.jspecify.annotations.Nullable;

public class MortarAndPestleItem extends Item implements MenuProvider {

    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;


    private final ContainerData data;



    public MortarAndPestleItem(Properties properties) {
        super(properties);
        this.data = new ContainerData() {

            @Override
            public int get(int dataId) {
                return 0;
            }

            @Override
            public void set(int dataId, int value) {

            }

            @Override
            public int getCount() {
                return 0;
            }
        };
    }


    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        return InteractionResult.SUCCESS;
    }


    @Override
    public Component getDisplayName() {
        return Component.translatable("item.celestialradiance.mortar_and_pestle");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        //return new MortarAndPestleMenu(containerId, inventory, this, this.data);
        return null;
    }
}
